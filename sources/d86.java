// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class d86 extends yq6 implements uv3, n16 {
    public n86 d;

    @Override // n16
    public final j28 b() {
        return null;
    }

    @Override // uv3
    public final void dispose() {
        d86 d86Var;
        Unsafe unsafe;
        long j;
        n86 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof d86) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = cz.a;
                    j = n86.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, mmf.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof n16) || ((n16) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof pr9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    yq6 yq6Var = (yq6) f;
                    Unsafe unsafe2 = cz.a;
                    long j3 = yq6.c;
                    pr9 pr9Var = (pr9) unsafe2.getObjectVolatile(yq6Var, j3);
                    if (pr9Var == null) {
                        pr9Var = new pr9(yq6Var);
                        unsafe2.putObjectVolatile(yq6Var, j3, pr9Var);
                    }
                    pr9 pr9Var2 = pr9Var;
                    while (true) {
                        Unsafe unsafe3 = cz.a;
                        long j4 = yq6.a;
                        d86Var = this;
                        if (unsafe3.compareAndSwapObject(d86Var, j4, f, pr9Var2)) {
                            yq6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(d86Var, j4) != f) {
                            break;
                        } else {
                            this = d86Var;
                        }
                    }
                    this = d86Var;
                }
            }
        }
    }

    @Override // n16
    public final boolean isActive() {
        return true;
    }

    public final n86 j() {
        n86 n86Var = this.d;
        if (n86Var != null) {
            return n86Var;
        }
        i46.f("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // yq6
    public final String toString() {
        return getClass().getSimpleName() + '@' + ie3.a(this) + "[job@" + ie3.a(j()) + ']';
    }
}
