// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class st2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(st2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(st2.class.getDeclaredField("_prev$volatile"));
    }

    public st2(e7a e7aVar) {
        this._prev$volatile = e7aVar;
    }

    public final void b() {
        cy.a.putObjectVolatile(this, b, (Object) null);
    }

    public final st2 c() {
        Object objectVolatile = cy.a.getObjectVolatile(this, a);
        if (objectVolatile == dg3.a) {
            return null;
        }
        return (st2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        st2 st2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            st2 st2Var2 = (st2) unsafe2.getObjectVolatile(this, j);
            while (st2Var2 != null && st2Var2.d()) {
                st2Var2 = (st2) cy.a.getObjectVolatile(st2Var2, j);
            }
            st2 c2 = c();
            c2.getClass();
            do {
                st2Var = c2;
                if (!st2Var.d()) {
                    break;
                } else {
                    c2 = st2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(st2Var, j);
                st2 st2Var3 = ((st2) objectVolatile) == null ? null : st2Var2;
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(st2Var, b, objectVolatile, st2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(st2Var, j) == objectVolatile);
            }
            if (st2Var2 != null) {
                unsafe.putObjectVolatile(st2Var2, a, st2Var);
            }
            if (!st2Var.d() || st2Var.c() == null) {
                if (st2Var2 == null || !st2Var2.d()) {
                    return;
                }
            }
        }
    }
}
