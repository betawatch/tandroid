// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class l26 extends rk6 implements ts3, xv5 {
    public v26 d;

    @Override // xv5
    public final ev7 b() {
        return null;
    }

    @Override // ts3
    public final void dispose() {
        l26 l26Var;
        Unsafe unsafe;
        long j;
        v26 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof l26) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = ny.a;
                    j = v26.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, ycg.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof xv5) || ((xv5) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof ki9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    rk6 rk6Var = (rk6) f;
                    Unsafe unsafe2 = ny.a;
                    long j3 = rk6.c;
                    ki9 ki9Var = (ki9) unsafe2.getObjectVolatile(rk6Var, j3);
                    if (ki9Var == null) {
                        ki9Var = new ki9(rk6Var);
                        unsafe2.putObjectVolatile(rk6Var, j3, ki9Var);
                    }
                    ki9 ki9Var2 = ki9Var;
                    while (true) {
                        Unsafe unsafe3 = ny.a;
                        long j4 = rk6.a;
                        l26Var = this;
                        if (unsafe3.compareAndSwapObject(l26Var, j4, f, ki9Var2)) {
                            rk6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(l26Var, j4) != f) {
                            break;
                        } else {
                            this = l26Var;
                        }
                    }
                    this = l26Var;
                }
            }
        }
    }

    @Override // xv5
    public final boolean isActive() {
        return true;
    }

    public final v26 j() {
        v26 v26Var = this.d;
        if (v26Var != null) {
            return v26Var;
        }
        uy5.f("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // rk6
    public final String toString() {
        return getClass().getSimpleName() + '@' + lb3.a(this) + "[job@" + lb3.a(j()) + ']';
    }
}
