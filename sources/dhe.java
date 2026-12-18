// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class dhe {
    public static final ad1 a(v03 v03Var) {
        Unsafe unsafe;
        ad1 ad1Var;
        ad1 ad1Var2;
        if (!(v03Var instanceof nu3)) {
            return new ad1(1, v03Var);
        }
        nu3 nu3Var = (nu3) v03Var;
        long j = nu3.n;
        loop0: while (true) {
            unsafe = ey.a;
            Object objectVolatile = unsafe.getObjectVolatile(nu3Var, j);
            ad1Var = null;
            cv3 cv3Var = hd8.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(nu3Var, j, cv3Var);
                ad1Var2 = null;
                break;
            }
            if (objectVolatile instanceof ad1) {
                do {
                    unsafe = ey.a;
                    if (unsafe.compareAndSwapObject(nu3Var, nu3.n, objectVolatile, cv3Var)) {
                        ad1Var2 = (ad1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(nu3Var, j) == objectVolatile);
            } else if (objectVolatile != cv3Var && !(objectVolatile instanceof Throwable)) {
                wd5.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (ad1Var2 != null) {
            long j2 = ad1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(ad1Var2, j2);
            if (!(objectVolatile2 instanceof mt2) || ((mt2) objectVolatile2).d == null) {
                unsafe.putIntVolatile(ad1Var2, ad1.f, 536870911);
                unsafe.putObjectVolatile(ad1Var2, j2, k9.a);
                ad1Var = ad1Var2;
            } else {
                ad1Var2.n();
            }
            if (ad1Var != null) {
                return ad1Var;
            }
        }
        return new ad1(2, v03Var);
    }
}
