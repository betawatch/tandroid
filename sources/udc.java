// default package

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class udc extends AtomicReference implements Runnable {
    public static final fw d;
    public static final fw e;
    public static final fw f;
    public static final fw h;
    public final /* synthetic */ byte a = 1;
    public final Callable b;
    public final /* synthetic */ Object c;

    static {
        byte b = 8;
        d = new fw(b);
        e = new fw(b);
        byte b2 = 16;
        f = new fw(b2);
        h = new fw(b2);
    }

    public udc(aqf aqfVar, Callable callable) {
        this.c = aqfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        xv5 xv5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof xv5;
            fw fwVar = e;
            if (!z2) {
                if (runnable != fwVar) {
                    break;
                }
            } else {
                xv5Var = (xv5) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == fwVar || compareAndSet(runnable, fwVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(xv5Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        fpf fpfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof fpf;
            fw fwVar = h;
            if (!z2) {
                if (runnable != fwVar) {
                    break;
                }
            } else {
                fpfVar = (fpf) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == fwVar || compareAndSet(runnable, fwVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(fpfVar);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object call;
        byte b = this.a;
        Callable callable = this.b;
        Object obj = null;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                vdc vdcVar = (vdc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = vdcVar.isDone();
                    fw fwVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, fwVar)) {
                                    a(currentThread);
                                }
                                if (isDone) {
                                    return;
                                }
                                vdcVar.m(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, fwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    vdcVar.l(null);
                                }
                            }
                        }
                    }
                    if (isDone) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                aqf aqfVar = (aqf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = aqfVar.isDone();
                    fw fwVar2 = f;
                    if (isDone2) {
                        call = null;
                    } else {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, fwVar2)) {
                                    b(currentThread2);
                                }
                                if (rof.f.f(aqfVar, null, new kof(th2))) {
                                    rof.g(aqfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, fwVar2)) {
                                    b(currentThread2);
                                }
                                if (rof.f.f(aqfVar, null, rof.h)) {
                                    rof.g(aqfVar);
                                }
                                throw th3;
                            }
                        }
                    }
                    if (!compareAndSet(currentThread2, fwVar2)) {
                        b(currentThread2);
                    }
                    if (isDone2) {
                        return;
                    }
                    if (call == null) {
                        call = rof.h;
                    }
                    if (rof.f.f(aqfVar, null, call)) {
                        rof.g(aqfVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        byte b = this.a;
        Callable callable = this.b;
        String str = "running=[NOT STARTED YET]";
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) get();
                if (runnable == d) {
                    str = "running=[DONE]";
                } else if (runnable instanceof xv5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = a10.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof fpf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = wx6.o("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return wx6.o(str, ", ", callable.toString());
        }
    }

    public udc(vdc vdcVar, Callable callable) {
        this.c = vdcVar;
        callable.getClass();
        this.b = callable;
    }
}
