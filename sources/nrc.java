// default package

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nrc extends AtomicReference implements Runnable {
    public static final rx d;
    public static final rx e;
    public static final rx f;
    public static final rx h;
    public final /* synthetic */ byte a = 0;
    public final Callable b;
    public final /* synthetic */ Object c;

    static {
        byte b = 8;
        d = new rx(b);
        e = new rx(b);
        byte b2 = 16;
        f = new rx(b2);
        h = new rx(b2);
    }

    public nrc(q5g q5gVar, Callable callable) {
        this.c = q5gVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        p46 p46Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof p46;
            rx rxVar = e;
            if (!z2) {
                if (runnable != rxVar) {
                    break;
                }
            } else {
                p46Var = (p46) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == rxVar || compareAndSet(runnable, rxVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(p46Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        v4g v4gVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof v4g;
            rx rxVar = h;
            if (!z2) {
                if (runnable != rxVar) {
                    break;
                }
            } else {
                v4gVar = (v4g) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == rxVar || compareAndSet(runnable, rxVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(v4gVar);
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
                orc orcVar = (orc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = orcVar.isDone();
                    rx rxVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, rxVar)) {
                                    a(currentThread);
                                }
                                if (isDone) {
                                    return;
                                }
                                orcVar.m(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, rxVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    orcVar.l(null);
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
                q5g q5gVar = (q5g) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = q5gVar.isDone();
                    rx rxVar2 = f;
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
                                if (!compareAndSet(currentThread2, rxVar2)) {
                                    b(currentThread2);
                                }
                                if (h4g.f.f(q5gVar, null, new a4g(th2))) {
                                    h4g.g(q5gVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, rxVar2)) {
                                    b(currentThread2);
                                }
                                if (h4g.f.f(q5gVar, null, h4g.h)) {
                                    h4g.g(q5gVar);
                                }
                                throw th3;
                            }
                        }
                    }
                    if (!compareAndSet(currentThread2, rxVar2)) {
                        b(currentThread2);
                    }
                    if (isDone2) {
                        return;
                    }
                    if (call == null) {
                        call = h4g.h;
                    }
                    if (h4g.f.f(q5gVar, null, call)) {
                        h4g.g(q5gVar);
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
                } else if (runnable instanceof p46) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = y50.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof v4g) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = yz6.m("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return yz6.m(str, ", ", callable.toString());
        }
    }

    public nrc(orc orcVar, Callable callable) {
        this.c = orcVar;
        callable.getClass();
        this.b = callable;
    }
}
