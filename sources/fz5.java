// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class fz5 extends wh6 implements fr3, bt5 {
    public pz5 d;

    @Override // bt5
    public final lr7 b() {
        return null;
    }

    @Override // fr3
    public final void dispose() {
        fz5 fz5Var;
        Unsafe unsafe;
        long j;
        pz5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof fz5) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = qx.a;
                    j = pz5.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, wld.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof bt5) || ((bt5) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof pf9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    wh6 wh6Var = (wh6) f;
                    Unsafe unsafe2 = qx.a;
                    long j3 = wh6.c;
                    pf9 pf9Var = (pf9) unsafe2.getObjectVolatile(wh6Var, j3);
                    if (pf9Var == null) {
                        pf9Var = new pf9(wh6Var);
                        unsafe2.putObjectVolatile(wh6Var, j3, pf9Var);
                    }
                    pf9 pf9Var2 = pf9Var;
                    while (true) {
                        Unsafe unsafe3 = qx.a;
                        long j4 = wh6.a;
                        fz5Var = this;
                        if (unsafe3.compareAndSwapObject(fz5Var, j4, f, pf9Var2)) {
                            wh6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(fz5Var, j4) != f) {
                            break;
                        } else {
                            this = fz5Var;
                        }
                    }
                    this = fz5Var;
                }
            }
        }
    }

    @Override // bt5
    public final boolean isActive() {
        return true;
    }

    public final pz5 j() {
        pz5 pz5Var = this.d;
        if (pz5Var != null) {
            return pz5Var;
        }
        pv5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // wh6
    public final String toString() {
        return getClass().getSimpleName() + '@' + kb3.a(this) + "[job@" + kb3.a(j()) + ']';
    }
}
