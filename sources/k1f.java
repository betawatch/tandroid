// default package

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k1f extends AtomicReference implements Runnable {
    public static final bx d;
    public static final bx e;
    public static final bx f;
    public static final bx h;
    public final /* synthetic */ byte a = 1;
    public final Callable b;
    public final /* synthetic */ Object c;

    static {
        byte b = 8;
        d = new bx(b);
        e = new bx(b);
        byte b2 = 16;
        f = new bx(b2);
        h = new bx(b2);
    }

    public k1f(efi efiVar, Callable callable) {
        this.c = efiVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        ty5 ty5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof ty5;
            bx bxVar = e;
            if (!z2) {
                if (runnable != bxVar) {
                    break;
                }
            } else {
                ty5Var = (ty5) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == bxVar || compareAndSet(runnable, bxVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(ty5Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        jei jeiVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof jei;
            bx bxVar = h;
            if (!z2) {
                if (runnable != bxVar) {
                    break;
                }
            } else {
                jeiVar = (jei) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == bxVar || compareAndSet(runnable, bxVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(jeiVar);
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
                l1f l1fVar = (l1f) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = l1fVar.isDone();
                    bx bxVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, bxVar)) {
                                    a(currentThread);
                                }
                                if (isDone) {
                                    return;
                                }
                                l1fVar.m(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, bxVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    l1fVar.l(null);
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
                efi efiVar = (efi) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = efiVar.isDone();
                    bx bxVar2 = f;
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
                                if (!compareAndSet(currentThread2, bxVar2)) {
                                    b(currentThread2);
                                }
                                if (vdi.f.f(efiVar, null, new odi(th2))) {
                                    vdi.g(efiVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, bxVar2)) {
                                    b(currentThread2);
                                }
                                if (vdi.f.f(efiVar, null, vdi.h)) {
                                    vdi.g(efiVar);
                                }
                                throw th3;
                            }
                        }
                    }
                    if (!compareAndSet(currentThread2, bxVar2)) {
                        b(currentThread2);
                    }
                    if (isDone2) {
                        return;
                    }
                    if (call == null) {
                        call = vdi.h;
                    }
                    if (vdi.f.f(efiVar, null, call)) {
                        vdi.g(efiVar);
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
                } else if (runnable instanceof ty5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = h50.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof jei) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = ss6.o("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return ss6.o(str, ", ", callable.toString());
        }
    }

    public k1f(l1f l1fVar, Callable callable) {
        this.c = l1fVar;
        callable.getClass();
        this.b = callable;
    }
}
