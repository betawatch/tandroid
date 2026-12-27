// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class b86 extends wq6 implements tv3, l16 {
    public l86 d;

    @Override // l16
    public final v18 b() {
        return null;
    }

    @Override // tv3
    public final void dispose() {
        b86 b86Var;
        Unsafe unsafe;
        long j;
        l86 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof b86) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = cz.a;
                    j = l86.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, blf.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof l16) || ((l16) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof qq9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    wq6 wq6Var = (wq6) f;
                    Unsafe unsafe2 = cz.a;
                    long j3 = wq6.c;
                    qq9 qq9Var = (qq9) unsafe2.getObjectVolatile(wq6Var, j3);
                    if (qq9Var == null) {
                        qq9Var = new qq9(wq6Var);
                        unsafe2.putObjectVolatile(wq6Var, j3, qq9Var);
                    }
                    qq9 qq9Var2 = qq9Var;
                    while (true) {
                        Unsafe unsafe3 = cz.a;
                        long j4 = wq6.a;
                        b86Var = this;
                        if (unsafe3.compareAndSwapObject(b86Var, j4, f, qq9Var2)) {
                            wq6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(b86Var, j4) != f) {
                            break;
                        } else {
                            this = b86Var;
                        }
                    }
                    this = b86Var;
                }
            }
        }
    }

    @Override // l16
    public final boolean isActive() {
        return true;
    }

    public final l86 j() {
        l86 l86Var = this.d;
        if (l86Var != null) {
            return l86Var;
        }
        g46.f("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // wq6
    public final String toString() {
        return getClass().getSimpleName() + '@' + he3.a(this) + "[job@" + he3.a(j()) + ']';
    }
}
