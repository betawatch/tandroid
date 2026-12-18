// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class d76 extends wp6 implements tu3, o06 {
    public n76 d;

    @Override // o06
    public final a18 b() {
        return null;
    }

    @Override // tu3
    public final void dispose() {
        d76 d76Var;
        Unsafe unsafe;
        long j;
        n76 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof d76) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = ey.a;
                    j = n76.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, q0e.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof o06) || ((o06) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof dq9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    wp6 wp6Var = (wp6) f;
                    Unsafe unsafe2 = ey.a;
                    long j3 = wp6.c;
                    dq9 dq9Var = (dq9) unsafe2.getObjectVolatile(wp6Var, j3);
                    if (dq9Var == null) {
                        dq9Var = new dq9(wp6Var);
                        unsafe2.putObjectVolatile(wp6Var, j3, dq9Var);
                    }
                    dq9 dq9Var2 = dq9Var;
                    while (true) {
                        Unsafe unsafe3 = ey.a;
                        long j4 = wp6.a;
                        d76Var = this;
                        if (unsafe3.compareAndSwapObject(d76Var, j4, f, dq9Var2)) {
                            wp6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(d76Var, j4) != f) {
                            break;
                        } else {
                            this = d76Var;
                        }
                    }
                    this = d76Var;
                }
            }
        }
    }

    @Override // o06
    public final boolean isActive() {
        return true;
    }

    public final n76 j() {
        n76 n76Var = this.d;
        if (n76Var != null) {
            return n76Var;
        }
        j36.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // wp6
    public final String toString() {
        return getClass().getSimpleName() + '@' + md3.a(this) + "[job@" + md3.a(j()) + ']';
    }
}
