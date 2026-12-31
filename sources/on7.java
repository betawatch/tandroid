// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class on7 extends f8a implements mn7 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(on7.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long i = jy.a.objectFieldOffset(on7.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile = ipg.a;

    public final boolean c() {
        return Math.max(jy.a.getIntVolatile(this, f8a.e), 0) == 0;
    }

    public final Object d(hx2 hx2Var) {
        boolean e = e();
        fgf fgfVar = fgf.a;
        if (!e) {
            xb1 a = m6h.a(c1i.a(hx2Var));
            try {
                a(new nn7(this, a));
                Object q = a.q();
                dy2 dy2Var = dy2.a;
                if (q != dy2Var) {
                    q = fgfVar;
                }
                if (q == dy2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return fgfVar;
    }

    public final boolean e() {
        on7 on7Var;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = f8a.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = jy.a;
                    long j2 = f8a.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 <= 1) {
                        on7Var = this;
                        break;
                    }
                    on7 on7Var2 = this;
                    on7Var = on7Var2;
                    if (!unsafe2.compareAndSwapInt(on7Var2, j2, intVolatile2, 1)) {
                        this = on7Var;
                    }
                }
            } else {
                on7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(on7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(on7Var, i, (Object) null);
                    return true;
                }
            }
            this = on7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = jy.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            xt2 xt2Var = ipg.a;
            if (objectVolatile != xt2Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = jy.a;
                    on7 on7Var = this;
                    if (unsafe2.compareAndSwapObject(on7Var, i, objectVolatile, xt2Var)) {
                        on7Var.b();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(on7Var, j) != objectVolatile) {
                            this = on7Var;
                            break;
                        }
                        this = on7Var;
                    }
                }
            }
        }
        une.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + x93.a(this) + "[isLocked=" + c() + ",owner=" + jy.a.getObjectVolatile(this, i) + ']';
    }
}
