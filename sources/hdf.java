// default package

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hdf extends AtomicReference implements Runnable {
    public static final yw d;
    public static final yw e;
    public static final yw f;
    public static final yw h;
    public final /* synthetic */ byte a = 1;
    public final Callable b;
    public final /* synthetic */ Object c;

    static {
        byte b = 8;
        d = new yw(b);
        e = new yw(b);
        byte b2 = 16;
        f = new yw(b2);
        h = new yw(b2);
    }

    public hdf(cqi cqiVar, Callable callable) {
        this.c = cqiVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        lt5 lt5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof lt5;
            yw ywVar = e;
            if (!z2) {
                if (runnable != ywVar) {
                    break;
                }
            } else {
                lt5Var = (lt5) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == ywVar || compareAndSet(runnable, ywVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(lt5Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        hpi hpiVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof hpi;
            yw ywVar = h;
            if (!z2) {
                if (runnable != ywVar) {
                    break;
                }
            } else {
                hpiVar = (hpi) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == ywVar || compareAndSet(runnable, ywVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(hpiVar);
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
                idf idfVar = (idf) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = idfVar.isDone();
                    yw ywVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, ywVar)) {
                                    a(currentThread);
                                }
                                if (isDone) {
                                    return;
                                }
                                idfVar.n(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, ywVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    idfVar.m(null);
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
                cqi cqiVar = (cqi) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = cqiVar.isDone();
                    yw ywVar2 = f;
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
                                if (!compareAndSet(currentThread2, ywVar2)) {
                                    b(currentThread2);
                                }
                                if (toi.f.f(cqiVar, null, new moi(th2))) {
                                    toi.g(cqiVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, ywVar2)) {
                                    b(currentThread2);
                                }
                                if (toi.f.f(cqiVar, null, toi.h)) {
                                    toi.g(cqiVar);
                                }
                                throw th3;
                            }
                        }
                    }
                    if (!compareAndSet(currentThread2, ywVar2)) {
                        b(currentThread2);
                    }
                    if (isDone2) {
                        return;
                    }
                    if (call == null) {
                        call = toi.h;
                    }
                    if (toi.f.f(cqiVar, null, call)) {
                        toi.g(cqiVar);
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
                } else if (runnable instanceof lt5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = b50.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof hpi) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = tm6.p("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return tm6.p(str, ", ", callable.toString());
        }
    }

    public hdf(idf idfVar, Callable callable) {
        this.c = idfVar;
        callable.getClass();
        this.b = callable;
    }
}
