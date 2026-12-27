// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ex7 extends pla implements cx7 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(ex7.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long i = cz.a.objectFieldOffset(ex7.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile = cmf.a;

    public final boolean c() {
        return Math.max(cz.a.getIntVolatile(this, pla.e), 0) == 0;
    }

    public final Object d(o13 o13Var) {
        boolean e = e();
        fce fceVar = fce.a;
        if (!e) {
            sd1 a = q1g.a(hwg.a(o13Var));
            try {
                a(new dx7(this, a));
                Object q = a.q();
                k23 k23Var = k23.a;
                if (q != k23Var) {
                    q = fceVar;
                }
                if (q == k23Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return fceVar;
    }

    public final boolean e() {
        ex7 ex7Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = pla.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    long j2 = pla.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 <= 1) {
                        ex7Var = this;
                        break;
                    }
                    ex7 ex7Var2 = this;
                    ex7Var = ex7Var2;
                    if (!unsafe2.compareAndSwapInt(ex7Var2, j2, intVolatile2, 1)) {
                        this = ex7Var;
                    }
                }
            } else {
                ex7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(ex7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(ex7Var, i, (Object) null);
                    return true;
                }
            }
            this = ex7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = cz.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            cy2 cy2Var = cmf.a;
            if (objectVolatile != cy2Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    ex7 ex7Var = this;
                    if (unsafe2.compareAndSwapObject(ex7Var, i, objectVolatile, cy2Var)) {
                        ex7Var.b();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(ex7Var, j) != objectVolatile) {
                            this = ex7Var;
                            break;
                        }
                        this = ex7Var;
                    }
                }
            }
        }
        ujd.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + he3.a(this) + "[isLocked=" + c() + ",owner=" + cz.a.getObjectVolatile(this, i) + ']';
    }
}
