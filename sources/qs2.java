// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class qs2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = dx.a;
        a = unsafe.objectFieldOffset(qs2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(qs2.class.getDeclaredField("_prev$volatile"));
    }

    public qs2(b4a b4aVar) {
        this._prev$volatile = b4aVar;
    }

    public final void b() {
        dx.a.putObjectVolatile(this, b, (Object) null);
    }

    public final qs2 c() {
        Object objectVolatile = dx.a.getObjectVolatile(this, a);
        if (objectVolatile == af3.a) {
            return null;
        }
        return (qs2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        qs2 qs2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = dx.a;
            long j = b;
            qs2 qs2Var2 = (qs2) unsafe2.getObjectVolatile(this, j);
            while (qs2Var2 != null && qs2Var2.d()) {
                qs2Var2 = (qs2) dx.a.getObjectVolatile(qs2Var2, j);
            }
            qs2 c2 = c();
            c2.getClass();
            do {
                qs2Var = c2;
                if (!qs2Var.d()) {
                    break;
                } else {
                    c2 = qs2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = dx.a.getObjectVolatile(qs2Var, j);
                qs2 qs2Var3 = ((qs2) objectVolatile) == null ? null : qs2Var2;
                do {
                    unsafe = dx.a;
                    if (unsafe.compareAndSwapObject(qs2Var, b, objectVolatile, qs2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(qs2Var, j) == objectVolatile);
            }
            if (qs2Var2 != null) {
                unsafe.putObjectVolatile(qs2Var2, a, qs2Var);
            }
            if (!qs2Var.d() || qs2Var.c() == null) {
                if (qs2Var2 == null || !qs2Var2.d()) {
                    return;
                }
            }
        }
    }
}
