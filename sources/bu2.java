// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class bu2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(bu2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(bu2.class.getDeclaredField("_prev$volatile"));
    }

    public bu2(daa daaVar) {
        this._prev$volatile = daaVar;
    }

    public final void b() {
        cy.a.putObjectVolatile(this, b, (Object) null);
    }

    public final bu2 c() {
        Object objectVolatile = cy.a.getObjectVolatile(this, a);
        if (objectVolatile == mg3.a) {
            return null;
        }
        return (bu2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        bu2 bu2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            bu2 bu2Var2 = (bu2) unsafe2.getObjectVolatile(this, j);
            while (bu2Var2 != null && bu2Var2.d()) {
                bu2Var2 = (bu2) cy.a.getObjectVolatile(bu2Var2, j);
            }
            bu2 c2 = c();
            c2.getClass();
            do {
                bu2Var = c2;
                if (!bu2Var.d()) {
                    break;
                } else {
                    c2 = bu2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(bu2Var, j);
                bu2 bu2Var3 = ((bu2) objectVolatile) == null ? null : bu2Var2;
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(bu2Var, b, objectVolatile, bu2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(bu2Var, j) == objectVolatile);
            }
            if (bu2Var2 != null) {
                unsafe.putObjectVolatile(bu2Var2, a, bu2Var);
            }
            if (!bu2Var.d() || bu2Var.c() == null) {
                if (bu2Var2 == null || !bu2Var2.d()) {
                    return;
                }
            }
        }
    }
}
