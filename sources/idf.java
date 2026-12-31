// default package

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class idf extends AtomicReference implements Runnable {
    public static final yw d;
    public static final yw e;
    public static final yw f;
    public static final yw h;
    public final /* synthetic */ byte a = 0;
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

    public idf(jqi jqiVar, Callable callable) {
        this.c = jqiVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        kv5 kv5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof kv5;
            yw ywVar = e;
            if (!z2) {
                if (runnable != ywVar) {
                    break;
                }
            } else {
                kv5Var = (kv5) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == ywVar || compareAndSet(runnable, ywVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(kv5Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        opi opiVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof opi;
            yw ywVar = h;
            if (!z2) {
                if (runnable != ywVar) {
                    break;
                }
            } else {
                opiVar = (opi) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == ywVar || compareAndSet(runnable, ywVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(opiVar);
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
                jdf jdfVar = (jdf) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = jdfVar.isDone();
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
                                jdfVar.n(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, ywVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    jdfVar.m(null);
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
                jqi jqiVar = (jqi) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = jqiVar.isDone();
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
                                if (api.f.f(jqiVar, null, new toi(th2))) {
                                    api.g(jqiVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, ywVar2)) {
                                    b(currentThread2);
                                }
                                if (api.f.f(jqiVar, null, api.h)) {
                                    api.g(jqiVar);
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
                        call = api.h;
                    }
                    if (api.f.f(jqiVar, null, call)) {
                        api.g(jqiVar);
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
                } else if (runnable instanceof kv5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = c50.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof opi) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = zo6.o("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return zo6.o(str, ", ", callable.toString());
        }
    }

    public idf(jdf jdfVar, Callable callable) {
        this.c = jdfVar;
        callable.getClass();
        this.b = callable;
    }
}
