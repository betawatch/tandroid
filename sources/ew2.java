// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ew2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = cz.a;
        a = unsafe.objectFieldOffset(ew2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ew2.class.getDeclaredField("_prev$volatile"));
    }

    public ew2(jha jhaVar) {
        this._prev$volatile = jhaVar;
    }

    public final void b() {
        cz.a.putObjectVolatile(this, b, (Object) null);
    }

    public final ew2 c() {
        Object objectVolatile = cz.a.getObjectVolatile(this, a);
        if (objectVolatile == gx3.c) {
            return null;
        }
        return (ew2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        ew2 ew2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = cz.a;
            long j = b;
            ew2 ew2Var2 = (ew2) unsafe2.getObjectVolatile(this, j);
            while (ew2Var2 != null && ew2Var2.d()) {
                ew2Var2 = (ew2) cz.a.getObjectVolatile(ew2Var2, j);
            }
            ew2 c2 = c();
            c2.getClass();
            do {
                ew2Var = c2;
                if (!ew2Var.d()) {
                    break;
                } else {
                    c2 = ew2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = cz.a.getObjectVolatile(ew2Var, j);
                ew2 ew2Var3 = ((ew2) objectVolatile) == null ? null : ew2Var2;
                do {
                    unsafe = cz.a;
                    if (unsafe.compareAndSwapObject(ew2Var, b, objectVolatile, ew2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(ew2Var, j) == objectVolatile);
            }
            if (ew2Var2 != null) {
                unsafe.putObjectVolatile(ew2Var2, a, ew2Var);
            }
            if (!ew2Var.d() || ew2Var.c() == null) {
                if (ew2Var2 == null || !ew2Var2.d()) {
                    return;
                }
            }
        }
    }
}
