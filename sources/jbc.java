// default package

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jbc extends AtomicReference implements Runnable {
    public static final rv d;
    public static final rv e;
    public static final rv f;
    public static final rv h;
    public final /* synthetic */ byte a = 0;
    public final Callable b;
    public final /* synthetic */ Object c;

    static {
        byte b = 8;
        d = new rv(b);
        e = new rv(b);
        byte b2 = 16;
        f = new rv(b2);
        h = new rv(b2);
    }

    public jbc(lnf lnfVar, Callable callable) {
        this.c = lnfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        uu5 uu5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof uu5;
            rv rvVar = e;
            if (!z2) {
                if (runnable != rvVar) {
                    break;
                }
            } else {
                uu5Var = (uu5) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == rvVar || compareAndSet(runnable, rvVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(uu5Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        qmf qmfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof qmf;
            rv rvVar = h;
            if (!z2) {
                if (runnable != rvVar) {
                    break;
                }
            } else {
                qmfVar = (qmf) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == rvVar || compareAndSet(runnable, rvVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(qmfVar);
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
                kbc kbcVar = (kbc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = kbcVar.isDone();
                    rv rvVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, rvVar)) {
                                    a(currentThread);
                                }
                                if (isDone) {
                                    return;
                                }
                                kbcVar.m(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, rvVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    kbcVar.l(null);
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
                lnf lnfVar = (lnf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = lnfVar.isDone();
                    rv rvVar2 = f;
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
                                if (!compareAndSet(currentThread2, rvVar2)) {
                                    b(currentThread2);
                                }
                                if (cmf.f.f(lnfVar, null, new vlf(th2))) {
                                    cmf.g(lnfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, rvVar2)) {
                                    b(currentThread2);
                                }
                                if (cmf.f.f(lnfVar, null, cmf.h)) {
                                    cmf.g(lnfVar);
                                }
                                throw th3;
                            }
                        }
                    }
                    if (!compareAndSet(currentThread2, rvVar2)) {
                        b(currentThread2);
                    }
                    if (isDone2) {
                        return;
                    }
                    if (call == null) {
                        call = cmf.h;
                    }
                    if (cmf.f.f(lnfVar, null, call)) {
                        cmf.g(lnfVar);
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
                } else if (runnable instanceof uu5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = m00.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof qmf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = sw6.o("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return sw6.o(str, ", ", callable.toString());
        }
    }

    public jbc(kbc kbcVar, Callable callable) {
        this.c = kbcVar;
        callable.getClass();
        this.b = callable;
    }
}
