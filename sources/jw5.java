// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class jw5 extends ze6 implements op3, gq5 {
    public tw5 d;

    @Override // gq5
    public final lo7 b() {
        return null;
    }

    @Override // op3
    public final void dispose() {
        jw5 jw5Var;
        Unsafe unsafe;
        long j;
        tw5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof jw5) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = ex.a;
                    j = tw5.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, vhd.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof gq5) || ((gq5) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof nc9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    ze6 ze6Var = (ze6) f;
                    Unsafe unsafe2 = ex.a;
                    long j3 = ze6.c;
                    nc9 nc9Var = (nc9) unsafe2.getObjectVolatile(ze6Var, j3);
                    if (nc9Var == null) {
                        nc9Var = new nc9(ze6Var);
                        unsafe2.putObjectVolatile(ze6Var, j3, nc9Var);
                    }
                    nc9 nc9Var2 = nc9Var;
                    while (true) {
                        Unsafe unsafe3 = ex.a;
                        long j4 = ze6.a;
                        jw5Var = this;
                        if (unsafe3.compareAndSwapObject(jw5Var, j4, f, nc9Var2)) {
                            ze6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(jw5Var, j4) != f) {
                            break;
                        } else {
                            this = jw5Var;
                        }
                    }
                    this = jw5Var;
                }
            }
        }
    }

    @Override // gq5
    public final boolean isActive() {
        return true;
    }

    public final tw5 j() {
        tw5 tw5Var = this.d;
        if (tw5Var != null) {
            return tw5Var;
        }
        us5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // ze6
    public final String toString() {
        return getClass().getSimpleName() + '@' + u93.a(this) + "[job@" + u93.a(j()) + ']';
    }
}
