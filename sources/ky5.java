// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class ky5 extends bh6 implements kq3, gs5 {
    public uy5 d;

    @Override // gs5
    public final vq7 b() {
        return null;
    }

    @Override // kq3
    public final void dispose() {
        ky5 ky5Var;
        Unsafe unsafe;
        long j;
        uy5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof ky5) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = dx.a;
                    j = uy5.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, wkd.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof gs5) || ((gs5) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof ze9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    bh6 bh6Var = (bh6) f;
                    Unsafe unsafe2 = dx.a;
                    long j3 = bh6.c;
                    ze9 ze9Var = (ze9) unsafe2.getObjectVolatile(bh6Var, j3);
                    if (ze9Var == null) {
                        ze9Var = new ze9(bh6Var);
                        unsafe2.putObjectVolatile(bh6Var, j3, ze9Var);
                    }
                    ze9 ze9Var2 = ze9Var;
                    while (true) {
                        Unsafe unsafe3 = dx.a;
                        long j4 = bh6.a;
                        ky5Var = this;
                        if (unsafe3.compareAndSwapObject(ky5Var, j4, f, ze9Var2)) {
                            bh6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(ky5Var, j4) != f) {
                            break;
                        } else {
                            this = ky5Var;
                        }
                    }
                    this = ky5Var;
                }
            }
        }
    }

    @Override // gs5
    public final boolean isActive() {
        return true;
    }

    public final uy5 j() {
        uy5 uy5Var = this.d;
        if (uy5Var != null) {
            return uy5Var;
        }
        uu5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // bh6
    public final String toString() {
        return getClass().getSimpleName() + '@' + ra3.a(this) + "[job@" + ra3.a(j()) + ']';
    }
}
