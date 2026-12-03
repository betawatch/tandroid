// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class a2e {
    public static final vb1 a(wy2 wy2Var) {
        Unsafe unsafe;
        vb1 vb1Var;
        vb1 vb1Var2;
        if (!(wy2Var instanceof zq3)) {
            return new vb1(1, wy2Var);
        }
        zq3 zq3Var = (zq3) wy2Var;
        long j = zq3.n;
        loop0: while (true) {
            unsafe = qx.a;
            Object objectVolatile = unsafe.getObjectVolatile(zq3Var, j);
            vb1Var = null;
            hu5 hu5Var = qdc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(zq3Var, j, hu5Var);
                vb1Var2 = null;
                break;
            }
            if (objectVolatile instanceof vb1) {
                do {
                    unsafe = qx.a;
                    if (unsafe.compareAndSwapObject(zq3Var, zq3.n, objectVolatile, hu5Var)) {
                        vb1Var2 = (vb1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(zq3Var, j) == objectVolatile);
            } else if (objectVolatile != hu5Var && !(objectVolatile instanceof Throwable)) {
                u95.h(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (vb1Var2 != null) {
            long j2 = vb1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(vb1Var2, j2);
            if (!(objectVolatile2 instanceof mr2) || ((mr2) objectVolatile2).d == null) {
                unsafe.putIntVolatile(vb1Var2, vb1.f, 536870911);
                unsafe.putObjectVolatile(vb1Var2, j2, h9.a);
                vb1Var = vb1Var2;
            } else {
                vb1Var2.n();
            }
            if (vb1Var != null) {
                return vb1Var;
            }
        }
        return new vb1(2, wy2Var);
    }
}
