// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class q1g {
    public static final sd1 a(o13 o13Var) {
        Unsafe unsafe;
        sd1 sd1Var;
        sd1 sd1Var2;
        if (!(o13Var instanceof nv3)) {
            return new sd1(1, o13Var);
        }
        nv3 nv3Var = (nv3) o13Var;
        long j = nv3.n;
        loop0: while (true) {
            unsafe = cz.a;
            Object objectVolatile = unsafe.getObjectVolatile(nv3Var, j);
            sd1Var = null;
            cy2 cy2Var = m9f.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(nv3Var, j, cy2Var);
                sd1Var2 = null;
                break;
            }
            if (objectVolatile instanceof sd1) {
                do {
                    unsafe = cz.a;
                    if (unsafe.compareAndSwapObject(nv3Var, nv3.n, objectVolatile, cy2Var)) {
                        sd1Var2 = (sd1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(nv3Var, j) == objectVolatile);
            } else if (objectVolatile != cy2Var && !(objectVolatile instanceof Throwable)) {
                we5.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (sd1Var2 != null) {
            long j2 = sd1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(sd1Var2, j2);
            if (!(objectVolatile2 instanceof gu2) || ((gu2) objectVolatile2).d == null) {
                unsafe.putIntVolatile(sd1Var2, sd1.f, 536870911);
                unsafe.putObjectVolatile(sd1Var2, j2, k9.a);
                sd1Var = sd1Var2;
            } else {
                sd1Var2.n();
            }
            if (sd1Var != null) {
                return sd1Var;
            }
        }
        return new sd1(2, o13Var);
    }
}
