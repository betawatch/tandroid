// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class a2e {
    public static final wb1 a(xy2 xy2Var) {
        Unsafe unsafe;
        wb1 wb1Var;
        wb1 wb1Var2;
        if (!(xy2Var instanceof ar3)) {
            return new wb1(1, xy2Var);
        }
        ar3 ar3Var = (ar3) xy2Var;
        long j = ar3.n;
        loop0: while (true) {
            unsafe = rx.a;
            Object objectVolatile = unsafe.getObjectVolatile(ar3Var, j);
            wb1Var = null;
            ju5 ju5Var = rdc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(ar3Var, j, ju5Var);
                wb1Var2 = null;
                break;
            }
            if (objectVolatile instanceof wb1) {
                do {
                    unsafe = rx.a;
                    if (unsafe.compareAndSwapObject(ar3Var, ar3.n, objectVolatile, ju5Var)) {
                        wb1Var2 = (wb1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(ar3Var, j) == objectVolatile);
            } else if (objectVolatile != ju5Var && !(objectVolatile instanceof Throwable)) {
                w95.i(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (wb1Var2 != null) {
            long j2 = wb1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(wb1Var2, j2);
            if (!(objectVolatile2 instanceof nr2) || ((nr2) objectVolatile2).d == null) {
                unsafe.putIntVolatile(wb1Var2, wb1.f, 536870911);
                unsafe.putObjectVolatile(wb1Var2, j2, h9.a);
                wb1Var = wb1Var2;
            } else {
                wb1Var2.n();
            }
            if (wb1Var != null) {
                return wb1Var;
            }
        }
        return new wb1(2, xy2Var);
    }
}
