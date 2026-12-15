// default package

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hgc extends AtomicReference implements Runnable {
    public static final pw d;
    public static final pw e;
    public static final pw f;
    public static final pw h;
    public final /* synthetic */ byte a = 0;
    public final Callable b;
    public final /* synthetic */ Object c;

    static {
        byte b = 8;
        d = new pw(b);
        e = new pw(b);
        byte b2 = 16;
        f = new pw(b2);
        h = new pw(b2);
    }

    public hgc(ksf ksfVar, Callable callable) {
        this.c = ksfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        ay5 ay5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof ay5;
            pw pwVar = e;
            if (!z2) {
                if (runnable != pwVar) {
                    break;
                }
            } else {
                ay5Var = (ay5) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == pwVar || compareAndSet(runnable, pwVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(ay5Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        prf prfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof prf;
            pw pwVar = h;
            if (!z2) {
                if (runnable != pwVar) {
                    break;
                }
            } else {
                prfVar = (prf) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == pwVar || compareAndSet(runnable, pwVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(prfVar);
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
                igc igcVar = (igc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = igcVar.isDone();
                    pw pwVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, pwVar)) {
                                    a(currentThread);
                                }
                                if (isDone) {
                                    return;
                                }
                                igcVar.m(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, pwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    igcVar.l(null);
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
                ksf ksfVar = (ksf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = ksfVar.isDone();
                    pw pwVar2 = f;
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
                                if (!compareAndSet(currentThread2, pwVar2)) {
                                    b(currentThread2);
                                }
                                if (brf.f.f(ksfVar, null, new uqf(th2))) {
                                    brf.g(ksfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, pwVar2)) {
                                    b(currentThread2);
                                }
                                if (brf.f.f(ksfVar, null, brf.h)) {
                                    brf.g(ksfVar);
                                }
                                throw th3;
                            }
                        }
                    }
                    if (!compareAndSet(currentThread2, pwVar2)) {
                        b(currentThread2);
                    }
                    if (isDone2) {
                        return;
                    }
                    if (call == null) {
                        call = brf.h;
                    }
                    if (brf.f.f(ksfVar, null, call)) {
                        brf.g(ksfVar);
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
                } else if (runnable instanceof ay5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder m = o40.m(str, ", ");
                m.append(callable.toString());
                return m.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof prf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = go4.x("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return go4.x(str, ", ", callable.toString());
        }
    }

    public hgc(igc igcVar, Callable callable) {
        this.c = igcVar;
        callable.getClass();
        this.b = callable;
    }
}
