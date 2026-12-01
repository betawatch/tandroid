// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class a1e {
    public static final jb1 a(dy2 dy2Var) {
        Unsafe unsafe;
        jb1 jb1Var;
        jb1 jb1Var2;
        if (!(dy2Var instanceof fq3)) {
            return new jb1(1, dy2Var);
        }
        fq3 fq3Var = (fq3) dy2Var;
        long j = fq3.n;
        loop0: while (true) {
            unsafe = dx.a;
            Object objectVolatile = unsafe.getObjectVolatile(fq3Var, j);
            jb1Var = null;
            yd3 yd3Var = ucc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(fq3Var, j, yd3Var);
                jb1Var2 = null;
                break;
            }
            if (objectVolatile instanceof jb1) {
                do {
                    unsafe = dx.a;
                    if (unsafe.compareAndSwapObject(fq3Var, fq3.n, objectVolatile, yd3Var)) {
                        jb1Var2 = (jb1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(fq3Var, j) == objectVolatile);
            } else if (objectVolatile != yd3Var && !(objectVolatile instanceof Throwable)) {
                b95.h(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (jb1Var2 != null) {
            long j2 = jb1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(jb1Var2, j2);
            if (!(objectVolatile2 instanceof zq2) || ((zq2) objectVolatile2).d == null) {
                unsafe.putIntVolatile(jb1Var2, jb1.f, 536870911);
                unsafe.putObjectVolatile(jb1Var2, j2, h9.a);
                jb1Var = jb1Var2;
            } else {
                jb1Var2.n();
            }
            if (jb1Var != null) {
                return jb1Var;
            }
        }
        return new jb1(2, dy2Var);
    }
}
