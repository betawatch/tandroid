// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class b1e {
    public static final jb1 a(dy2 dy2Var) {
        Unsafe unsafe;
        jb1 jb1Var;
        jb1 jb1Var2;
        if (!(dy2Var instanceof eq3)) {
            return new jb1(1, dy2Var);
        }
        eq3 eq3Var = (eq3) dy2Var;
        long j = eq3.n;
        loop0: while (true) {
            unsafe = dx.a;
            Object objectVolatile = unsafe.getObjectVolatile(eq3Var, j);
            jb1Var = null;
            yd3 yd3Var = wcc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(eq3Var, j, yd3Var);
                jb1Var2 = null;
                break;
            }
            if (objectVolatile instanceof jb1) {
                do {
                    unsafe = dx.a;
                    if (unsafe.compareAndSwapObject(eq3Var, eq3.n, objectVolatile, yd3Var)) {
                        jb1Var2 = (jb1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(eq3Var, j) == objectVolatile);
            } else if (objectVolatile != yd3Var && !(objectVolatile instanceof Throwable)) {
                a95.h(objectVolatile, "Inconsistent state ");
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
