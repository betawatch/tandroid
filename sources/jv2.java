// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class jv2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = ey.a;
        a = unsafe.objectFieldOffset(jv2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(jv2.class.getDeclaredField("_prev$volatile"));
    }

    public jv2(bga bgaVar) {
        this._prev$volatile = bgaVar;
    }

    public final void b() {
        ey.a.putObjectVolatile(this, b, (Object) null);
    }

    public final jv2 c() {
        Object objectVolatile = ey.a.getObjectVolatile(this, a);
        if (objectVolatile == dj3.a) {
            return null;
        }
        return (jv2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        jv2 jv2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ey.a;
            long j = b;
            jv2 jv2Var2 = (jv2) unsafe2.getObjectVolatile(this, j);
            while (jv2Var2 != null && jv2Var2.d()) {
                jv2Var2 = (jv2) ey.a.getObjectVolatile(jv2Var2, j);
            }
            jv2 c2 = c();
            c2.getClass();
            do {
                jv2Var = c2;
                if (!jv2Var.d()) {
                    break;
                } else {
                    c2 = jv2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ey.a.getObjectVolatile(jv2Var, j);
                jv2 jv2Var3 = ((jv2) objectVolatile) == null ? null : jv2Var2;
                do {
                    unsafe = ey.a;
                    if (unsafe.compareAndSwapObject(jv2Var, b, objectVolatile, jv2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(jv2Var, j) == objectVolatile);
            }
            if (jv2Var2 != null) {
                unsafe.putObjectVolatile(jv2Var2, a, jv2Var);
            }
            if (!jv2Var.d() || jv2Var.c() == null) {
                if (jv2Var2 == null || !jv2Var2.d()) {
                    return;
                }
            }
        }
    }
}
