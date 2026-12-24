// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class l86 extends fr6 implements aw3, v16 {
    public v86 d;

    @Override // v16
    public final o28 b() {
        return null;
    }

    @Override // aw3
    public final void dispose() {
        l86 l86Var;
        Unsafe unsafe;
        long j;
        v86 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof l86) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = ez.a;
                    j = v86.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, e3e.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof v16) || ((v16) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof vr9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    fr6 fr6Var = (fr6) f;
                    Unsafe unsafe2 = ez.a;
                    long j3 = fr6.c;
                    vr9 vr9Var = (vr9) unsafe2.getObjectVolatile(fr6Var, j3);
                    if (vr9Var == null) {
                        vr9Var = new vr9(fr6Var);
                        unsafe2.putObjectVolatile(fr6Var, j3, vr9Var);
                    }
                    vr9 vr9Var2 = vr9Var;
                    while (true) {
                        Unsafe unsafe3 = ez.a;
                        long j4 = fr6.a;
                        l86Var = this;
                        if (unsafe3.compareAndSwapObject(l86Var, j4, f, vr9Var2)) {
                            fr6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(l86Var, j4) != f) {
                            break;
                        } else {
                            this = l86Var;
                        }
                    }
                    this = l86Var;
                }
            }
        }
    }

    @Override // v16
    public final boolean isActive() {
        return true;
    }

    public final v86 j() {
        v86 v86Var = this.d;
        if (v86Var != null) {
            return v86Var;
        }
        q46.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // fr6
    public final String toString() {
        return getClass().getSimpleName() + '@' + qe3.a(this) + "[job@" + qe3.a(j()) + ']';
    }
}
