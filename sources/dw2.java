// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class dw2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = cz.a;
        a = unsafe.objectFieldOffset(dw2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(dw2.class.getDeclaredField("_prev$volatile"));
    }

    public dw2(kga kgaVar) {
        this._prev$volatile = kgaVar;
    }

    public final void b() {
        cz.a.putObjectVolatile(this, b, (Object) null);
    }

    public final dw2 c() {
        Object objectVolatile = cz.a.getObjectVolatile(this, a);
        if (objectVolatile == fx3.c) {
            return null;
        }
        return (dw2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        dw2 dw2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = cz.a;
            long j = b;
            dw2 dw2Var2 = (dw2) unsafe2.getObjectVolatile(this, j);
            while (dw2Var2 != null && dw2Var2.d()) {
                dw2Var2 = (dw2) cz.a.getObjectVolatile(dw2Var2, j);
            }
            dw2 c2 = c();
            c2.getClass();
            do {
                dw2Var = c2;
                if (!dw2Var.d()) {
                    break;
                } else {
                    c2 = dw2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = cz.a.getObjectVolatile(dw2Var, j);
                dw2 dw2Var3 = ((dw2) objectVolatile) == null ? null : dw2Var2;
                do {
                    unsafe = cz.a;
                    if (unsafe.compareAndSwapObject(dw2Var, b, objectVolatile, dw2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(dw2Var, j) == objectVolatile);
            }
            if (dw2Var2 != null) {
                unsafe.putObjectVolatile(dw2Var2, a, dw2Var);
            }
            if (!dw2Var.d() || dw2Var.c() == null) {
                if (dw2Var2 == null || !dw2Var2.d()) {
                    return;
                }
            }
        }
    }
}
