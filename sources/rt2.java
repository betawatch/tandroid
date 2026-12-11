// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class rt2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = ay.a;
        a = unsafe.objectFieldOffset(rt2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(rt2.class.getDeclaredField("_prev$volatile"));
    }

    public rt2(y6a y6aVar) {
        this._prev$volatile = y6aVar;
    }

    public final void b() {
        ay.a.putObjectVolatile(this, b, (Object) null);
    }

    public final rt2 c() {
        Object objectVolatile = ay.a.getObjectVolatile(this, a);
        if (objectVolatile == cg3.a) {
            return null;
        }
        return (rt2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        rt2 rt2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ay.a;
            long j = b;
            rt2 rt2Var2 = (rt2) unsafe2.getObjectVolatile(this, j);
            while (rt2Var2 != null && rt2Var2.d()) {
                rt2Var2 = (rt2) ay.a.getObjectVolatile(rt2Var2, j);
            }
            rt2 c2 = c();
            c2.getClass();
            do {
                rt2Var = c2;
                if (!rt2Var.d()) {
                    break;
                } else {
                    c2 = rt2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ay.a.getObjectVolatile(rt2Var, j);
                rt2 rt2Var3 = ((rt2) objectVolatile) == null ? null : rt2Var2;
                do {
                    unsafe = ay.a;
                    if (unsafe.compareAndSwapObject(rt2Var, b, objectVolatile, rt2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(rt2Var, j) == objectVolatile);
            }
            if (rt2Var2 != null) {
                unsafe.putObjectVolatile(rt2Var2, a, rt2Var);
            }
            if (!rt2Var.d() || rt2Var.c() == null) {
                if (rt2Var2 == null || !rt2Var2.d()) {
                    return;
                }
            }
        }
    }
}
