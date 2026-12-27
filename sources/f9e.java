// default package

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f9e extends AtomicReference implements Runnable {
    public static final px d;
    public static final px e;
    public static final px f;
    public static final px h;
    public final /* synthetic */ byte a = 0;
    public final Callable b;
    public final /* synthetic */ Object c;

    static {
        byte b = 8;
        d = new px(b);
        e = new px(b);
        byte b2 = 16;
        f = new px(b2);
        h = new px(b2);
    }

    public f9e(hnh hnhVar, Callable callable) {
        this.c = hnhVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        f46 f46Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof f46;
            px pxVar = e;
            if (!z2) {
                if (runnable != pxVar) {
                    break;
                }
            } else {
                f46Var = (f46) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == pxVar || compareAndSet(runnable, pxVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(f46Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        mmh mmhVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof mmh;
            px pxVar = h;
            if (!z2) {
                if (runnable != pxVar) {
                    break;
                }
            } else {
                mmhVar = (mmh) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == pxVar || compareAndSet(runnable, pxVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(mmhVar);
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
                g9e g9eVar = (g9e) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = g9eVar.isDone();
                    px pxVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, pxVar)) {
                                    a(currentThread);
                                }
                                if (isDone) {
                                    return;
                                }
                                g9eVar.m(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, pxVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    g9eVar.l(null);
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
                hnh hnhVar = (hnh) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = hnhVar.isDone();
                    px pxVar2 = f;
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
                                if (!compareAndSet(currentThread2, pxVar2)) {
                                    b(currentThread2);
                                }
                                if (ylh.f.f(hnhVar, null, new rlh(th2))) {
                                    ylh.g(hnhVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, pxVar2)) {
                                    b(currentThread2);
                                }
                                if (ylh.f.f(hnhVar, null, ylh.h)) {
                                    ylh.g(hnhVar);
                                }
                                throw th3;
                            }
                        }
                    }
                    if (!compareAndSet(currentThread2, pxVar2)) {
                        b(currentThread2);
                    }
                    if (isDone2) {
                        return;
                    }
                    if (call == null) {
                        call = ylh.h;
                    }
                    if (ylh.f.f(hnhVar, null, call)) {
                        ylh.g(hnhVar);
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
                } else if (runnable instanceof f46) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = w50.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof mmh) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = cz6.n("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return cz6.n(str, ", ", callable.toString());
        }
    }

    public f9e(g9e g9eVar, Callable callable) {
        this.c = g9eVar;
        callable.getClass();
        this.b = callable;
    }
}
