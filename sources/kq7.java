// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kq7 extends jda implements iq7 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(kq7.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long i = cy.a.objectFieldOffset(kq7.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile = uqd.a;

    public final boolean c() {
        return Math.max(cy.a.getIntVolatile(this, jda.e), 0) == 0;
    }

    public final Object d(qz2 qz2Var) {
        boolean e = e();
        ojc ojcVar = ojc.a;
        if (!e) {
            jc1 a = l6e.a(f1f.a(qz2Var));
            try {
                a(new jq7(this, a));
                Object q = a.q();
                m03 m03Var = m03.a;
                if (q != m03Var) {
                    q = ojcVar;
                }
                if (q == m03Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return ojcVar;
    }

    public final boolean e() {
        kq7 kq7Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = jda.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    long j2 = jda.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 <= 1) {
                        kq7Var = this;
                        break;
                    }
                    kq7 kq7Var2 = this;
                    kq7Var = kq7Var2;
                    if (!unsafe2.compareAndSwapInt(kq7Var2, j2, intVolatile2, 1)) {
                        this = kq7Var;
                    }
                }
            } else {
                kq7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(kq7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(kq7Var, i, (Object) null);
                    return true;
                }
            }
            this = kq7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = cy.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            zk9 zk9Var = uqd.a;
            if (objectVolatile != zk9Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    kq7 kq7Var = this;
                    if (unsafe2.compareAndSwapObject(kq7Var, i, objectVolatile, zk9Var)) {
                        kq7Var.b();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(kq7Var, j) != objectVolatile) {
                            this = kq7Var;
                            break;
                        }
                        this = kq7Var;
                    }
                }
            }
        }
        trb.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + gc3.a(this) + "[isLocked=" + c() + ",owner=" + cy.a.getObjectVolatile(this, i) + ']';
    }
}
