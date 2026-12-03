// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class it2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = qx.a;
        a = unsafe.objectFieldOffset(it2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(it2.class.getDeclaredField("_prev$volatile"));
    }

    public it2(s4a s4aVar) {
        this._prev$volatile = s4aVar;
    }

    public final void b() {
        qx.a.putObjectVolatile(this, b, (Object) null);
    }

    public final it2 c() {
        Object objectVolatile = qx.a.getObjectVolatile(this, a);
        if (objectVolatile == tf3.a) {
            return null;
        }
        return (it2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        it2 it2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = qx.a;
            long j = b;
            it2 it2Var2 = (it2) unsafe2.getObjectVolatile(this, j);
            while (it2Var2 != null && it2Var2.d()) {
                it2Var2 = (it2) qx.a.getObjectVolatile(it2Var2, j);
            }
            it2 c2 = c();
            c2.getClass();
            do {
                it2Var = c2;
                if (!it2Var.d()) {
                    break;
                } else {
                    c2 = it2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = qx.a.getObjectVolatile(it2Var, j);
                it2 it2Var3 = ((it2) objectVolatile) == null ? null : it2Var2;
                do {
                    unsafe = qx.a;
                    if (unsafe.compareAndSwapObject(it2Var, b, objectVolatile, it2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(it2Var, j) == objectVolatile);
            }
            if (it2Var2 != null) {
                unsafe.putObjectVolatile(it2Var2, a, it2Var);
            }
            if (!it2Var.d() || it2Var.c() == null) {
                if (it2Var2 == null || !it2Var2.d()) {
                    return;
                }
            }
        }
    }
}
