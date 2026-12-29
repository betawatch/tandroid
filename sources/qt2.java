// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class qt2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = ny.a;
        a = unsafe.objectFieldOffset(qt2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(qt2.class.getDeclaredField("_prev$volatile"));
    }

    public qt2(k9a k9aVar) {
        this._prev$volatile = k9aVar;
    }

    public final void b() {
        ny.a.putObjectVolatile(this, b, (Object) null);
    }

    public final qt2 c() {
        Object objectVolatile = ny.a.getObjectVolatile(this, a);
        if (objectVolatile == fu3.c) {
            return null;
        }
        return (qt2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        qt2 qt2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ny.a;
            long j = b;
            qt2 qt2Var2 = (qt2) unsafe2.getObjectVolatile(this, j);
            while (qt2Var2 != null && qt2Var2.d()) {
                qt2Var2 = (qt2) ny.a.getObjectVolatile(qt2Var2, j);
            }
            qt2 c2 = c();
            c2.getClass();
            do {
                qt2Var = c2;
                if (!qt2Var.d()) {
                    break;
                } else {
                    c2 = qt2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ny.a.getObjectVolatile(qt2Var, j);
                qt2 qt2Var3 = ((qt2) objectVolatile) == null ? null : qt2Var2;
                do {
                    unsafe = ny.a;
                    if (unsafe.compareAndSwapObject(qt2Var, b, objectVolatile, qt2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(qt2Var, j) == objectVolatile);
            }
            if (qt2Var2 != null) {
                unsafe.putObjectVolatile(qt2Var2, a, qt2Var);
            }
            if (!qt2Var.d() || qt2Var.c() == null) {
                if (qt2Var2 == null || !qt2Var2.d()) {
                    return;
                }
            }
        }
    }
}
