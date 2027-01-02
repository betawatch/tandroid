// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class er2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = iy.a;
        a = unsafe.objectFieldOffset(er2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(er2.class.getDeclaredField("_prev$volatile"));
    }

    public er2(zy9 zy9Var) {
        this._prev$volatile = zy9Var;
    }

    public final void b() {
        iy.a.putObjectVolatile(this, b, (Object) null);
    }

    public final er2 c() {
        Object objectVolatile = iy.a.getObjectVolatile(this, a);
        if (objectVolatile == eo3.e) {
            return null;
        }
        return (er2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        er2 er2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = iy.a;
            long j = b;
            er2 er2Var2 = (er2) unsafe2.getObjectVolatile(this, j);
            while (er2Var2 != null && er2Var2.d()) {
                er2Var2 = (er2) iy.a.getObjectVolatile(er2Var2, j);
            }
            er2 c2 = c();
            c2.getClass();
            do {
                er2Var = c2;
                if (!er2Var.d()) {
                    break;
                } else {
                    c2 = er2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = iy.a.getObjectVolatile(er2Var, j);
                er2 er2Var3 = ((er2) objectVolatile) == null ? null : er2Var2;
                do {
                    unsafe = iy.a;
                    if (unsafe.compareAndSwapObject(er2Var, b, objectVolatile, er2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(er2Var, j) == objectVolatile);
            }
            if (er2Var2 != null) {
                unsafe.putObjectVolatile(er2Var2, a, er2Var);
            }
            if (!er2Var.d() || er2Var.c() == null) {
                if (er2Var2 == null || !er2Var2.d()) {
                    return;
                }
            }
        }
    }
}
