// default package

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class fcc extends AtomicReference implements Runnable {
    public static final fw d;
    public static final fw e;
    public static final fw f;
    public static final fw h;
    public final /* synthetic */ byte a = 0;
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

    public fcc(lof lofVar, Callable callable) {
        this.c = lofVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        pv5 pv5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof pv5;
            fw fwVar = e;
            if (!z2) {
                if (runnable != fwVar) {
                    break;
                }
            } else {
                pv5Var = (pv5) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == fwVar || compareAndSet(runnable, fwVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(pv5Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        qnf qnfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof qnf;
            fw fwVar = h;
            if (!z2) {
                if (runnable != fwVar) {
                    break;
                }
            } else {
                qnfVar = (qnf) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == fwVar || compareAndSet(runnable, fwVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(qnfVar);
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
                gcc gccVar = (gcc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = gccVar.isDone();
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
                                gccVar.m(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, fwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    gccVar.l(null);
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
                lof lofVar = (lof) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = lofVar.isDone();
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
                                if (cnf.f.f(lofVar, null, new vmf(th2))) {
                                    cnf.g(lofVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, fwVar2)) {
                                    b(currentThread2);
                                }
                                if (cnf.f.f(lofVar, null, cnf.h)) {
                                    cnf.g(lofVar);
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
                        call = cnf.h;
                    }
                    if (cnf.f.f(lofVar, null, call)) {
                        cnf.g(lofVar);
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
                } else if (runnable instanceof pv5) {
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
                } else if (runnable2 instanceof qnf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = en4.x("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return en4.x(str, ", ", callable.toString());
        }
    }

    public fcc(gcc gccVar, Callable callable) {
        this.c = gccVar;
        callable.getClass();
        this.b = callable;
    }
}
