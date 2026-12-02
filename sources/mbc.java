// default package

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mbc extends AtomicReference implements Runnable {
    public static final rv d;
    public static final rv e;
    public static final rv f;
    public static final rv h;
    public final /* synthetic */ byte a = 1;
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

    public mbc(mnf mnfVar, Callable callable) {
        this.c = mnfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        tu5 tu5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof tu5;
            rv rvVar = e;
            if (!z2) {
                if (runnable != rvVar) {
                    break;
                }
            } else {
                tu5Var = (tu5) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == rvVar || compareAndSet(runnable, rvVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(tu5Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        rmf rmfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof rmf;
            rv rvVar = h;
            if (!z2) {
                if (runnable != rvVar) {
                    break;
                }
            } else {
                rmfVar = (rmf) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == rvVar || compareAndSet(runnable, rvVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(rmfVar);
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
                nbc nbcVar = (nbc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = nbcVar.isDone();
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
                                nbcVar.m(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, rvVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    nbcVar.l(null);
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
                mnf mnfVar = (mnf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = mnfVar.isDone();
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
                                if (dmf.f.f(mnfVar, null, new wlf(th2))) {
                                    dmf.g(mnfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, rvVar2)) {
                                    b(currentThread2);
                                }
                                if (dmf.f.f(mnfVar, null, dmf.h)) {
                                    dmf.g(mnfVar);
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
                        call = dmf.h;
                    }
                    if (dmf.f.f(mnfVar, null, call)) {
                        dmf.g(mnfVar);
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
                } else if (runnable instanceof tu5) {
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
                } else if (runnable2 instanceof rmf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = rw6.o("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return rw6.o(str, ", ", callable.toString());
        }
    }

    public mbc(nbc nbcVar, Callable callable) {
        this.c = nbcVar;
        callable.getClass();
        this.b = callable;
    }
}
