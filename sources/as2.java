// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class as2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = jy.a;
        a = unsafe.objectFieldOffset(as2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(as2.class.getDeclaredField("_prev$volatile"));
    }

    public as2(j3a j3aVar) {
        this._prev$volatile = j3aVar;
    }

    public final void b() {
        jy.a.putObjectVolatile(this, b, (Object) null);
    }

    public final as2 c() {
        Object objectVolatile = jy.a.getObjectVolatile(this, a);
        if (objectVolatile == ps3.c) {
            return null;
        }
        return (as2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        as2 as2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = jy.a;
            long j = b;
            as2 as2Var2 = (as2) unsafe2.getObjectVolatile(this, j);
            while (as2Var2 != null && as2Var2.d()) {
                as2Var2 = (as2) jy.a.getObjectVolatile(as2Var2, j);
            }
            as2 c2 = c();
            c2.getClass();
            do {
                as2Var = c2;
                if (!as2Var.d()) {
                    break;
                } else {
                    c2 = as2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = jy.a.getObjectVolatile(as2Var, j);
                as2 as2Var3 = ((as2) objectVolatile) == null ? null : as2Var2;
                do {
                    unsafe = jy.a;
                    if (unsafe.compareAndSwapObject(as2Var, b, objectVolatile, as2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(as2Var, j) == objectVolatile);
            }
            if (as2Var2 != null) {
                unsafe.putObjectVolatile(as2Var2, a, as2Var);
            }
            if (!as2Var.d() || as2Var.c() == null) {
                if (as2Var2 == null || !as2Var2.d()) {
                    return;
                }
            }
        }
    }
}
