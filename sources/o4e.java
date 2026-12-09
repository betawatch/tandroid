// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class o4e {
    public static final gc1 a(gz2 gz2Var) {
        Unsafe unsafe;
        gc1 gc1Var;
        gc1 gc1Var2;
        if (!(gz2Var instanceof ir3)) {
            return new gc1(1, gz2Var);
        }
        ir3 ir3Var = (ir3) gz2Var;
        long j = ir3.n;
        loop0: while (true) {
            unsafe = cy.a;
            Object objectVolatile = unsafe.getObjectVolatile(ir3Var, j);
            gc1Var = null;
            sv2 sv2Var = hgc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(ir3Var, j, sv2Var);
                gc1Var2 = null;
                break;
            }
            if (objectVolatile instanceof gc1) {
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(ir3Var, ir3.n, objectVolatile, sv2Var)) {
                        gc1Var2 = (gc1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(ir3Var, j) == objectVolatile);
            } else if (objectVolatile != sv2Var && !(objectVolatile instanceof Throwable)) {
                pb5.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (gc1Var2 != null) {
            long j2 = gc1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(gc1Var2, j2);
            if (!(objectVolatile2 instanceof wr2) || ((wr2) objectVolatile2).d == null) {
                unsafe.putIntVolatile(gc1Var2, gc1.f, 536870911);
                unsafe.putObjectVolatile(gc1Var2, j2, j9.a);
                gc1Var = gc1Var2;
            } else {
                gc1Var2.n();
            }
            if (gc1Var != null) {
                return gc1Var;
            }
        }
        return new gc1(2, gz2Var);
    }
}
