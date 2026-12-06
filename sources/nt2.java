// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class nt2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = wx.a;
        a = unsafe.objectFieldOffset(nt2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(nt2.class.getDeclaredField("_prev$volatile"));
    }

    public nt2(k6a k6aVar) {
        this._prev$volatile = k6aVar;
    }

    public final void b() {
        wx.a.putObjectVolatile(this, b, (Object) null);
    }

    public final nt2 c() {
        Object objectVolatile = wx.a.getObjectVolatile(this, a);
        if (objectVolatile == zf3.a) {
            return null;
        }
        return (nt2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        nt2 nt2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = wx.a;
            long j = b;
            nt2 nt2Var2 = (nt2) unsafe2.getObjectVolatile(this, j);
            while (nt2Var2 != null && nt2Var2.d()) {
                nt2Var2 = (nt2) wx.a.getObjectVolatile(nt2Var2, j);
            }
            nt2 c2 = c();
            c2.getClass();
            do {
                nt2Var = c2;
                if (!nt2Var.d()) {
                    break;
                } else {
                    c2 = nt2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = wx.a.getObjectVolatile(nt2Var, j);
                nt2 nt2Var3 = ((nt2) objectVolatile) == null ? null : nt2Var2;
                do {
                    unsafe = wx.a;
                    if (unsafe.compareAndSwapObject(nt2Var, b, objectVolatile, nt2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(nt2Var, j) == objectVolatile);
            }
            if (nt2Var2 != null) {
                unsafe.putObjectVolatile(nt2Var2, a, nt2Var);
            }
            if (!nt2Var.d() || nt2Var.c() == null) {
                if (nt2Var2 == null || !nt2Var2.d()) {
                    return;
                }
            }
        }
    }
}
