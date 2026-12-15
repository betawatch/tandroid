// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class du2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(du2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(du2.class.getDeclaredField("_prev$volatile"));
    }

    public du2(c8a c8aVar) {
        this._prev$volatile = c8aVar;
    }

    public final void b() {
        cy.a.putObjectVolatile(this, b, (Object) null);
    }

    public final du2 c() {
        Object objectVolatile = cy.a.getObjectVolatile(this, a);
        if (objectVolatile == pg3.a) {
            return null;
        }
        return (du2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        du2 du2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            du2 du2Var2 = (du2) unsafe2.getObjectVolatile(this, j);
            while (du2Var2 != null && du2Var2.d()) {
                du2Var2 = (du2) cy.a.getObjectVolatile(du2Var2, j);
            }
            du2 c2 = c();
            c2.getClass();
            do {
                du2Var = c2;
                if (!du2Var.d()) {
                    break;
                } else {
                    c2 = du2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(du2Var, j);
                du2 du2Var3 = ((du2) objectVolatile) == null ? null : du2Var2;
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(du2Var, b, objectVolatile, du2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(du2Var, j) == objectVolatile);
            }
            if (du2Var2 != null) {
                unsafe.putObjectVolatile(du2Var2, a, du2Var);
            }
            if (!du2Var.d() || du2Var.c() == null) {
                if (du2Var2 == null || !du2Var2.d()) {
                    return;
                }
            }
        }
    }
}
