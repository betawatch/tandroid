// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ts2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = fy.a;
        a = unsafe.objectFieldOffset(ts2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ts2.class.getDeclaredField("_prev$volatile"));
    }

    public ts2(a2a a2aVar) {
        this._prev$volatile = a2aVar;
    }

    public final void b() {
        fy.a.putObjectVolatile(this, b, (Object) null);
    }

    public final ts2 c() {
        Object objectVolatile = fy.a.getObjectVolatile(this, a);
        if (objectVolatile == df3.a) {
            return null;
        }
        return (ts2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        ts2 ts2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = fy.a;
            long j = b;
            ts2 ts2Var2 = (ts2) unsafe2.getObjectVolatile(this, j);
            while (ts2Var2 != null && ts2Var2.d()) {
                ts2Var2 = (ts2) fy.a.getObjectVolatile(ts2Var2, j);
            }
            ts2 c2 = c();
            c2.getClass();
            do {
                ts2Var = c2;
                if (!ts2Var.d()) {
                    break;
                } else {
                    c2 = ts2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = fy.a.getObjectVolatile(ts2Var, j);
                ts2 ts2Var3 = ((ts2) objectVolatile) == null ? null : ts2Var2;
                do {
                    unsafe = fy.a;
                    if (unsafe.compareAndSwapObject(ts2Var, b, objectVolatile, ts2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(ts2Var, j) == objectVolatile);
            }
            if (ts2Var2 != null) {
                unsafe.putObjectVolatile(ts2Var2, a, ts2Var);
            }
            if (!ts2Var.d() || ts2Var.c() == null) {
                if (ts2Var2 == null || !ts2Var2.d()) {
                    return;
                }
            }
        }
    }
}
