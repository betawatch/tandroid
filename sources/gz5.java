// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class gz5 extends xh6 implements gr3, ct5 {
    public qz5 d;

    @Override // ct5
    public final lr7 b() {
        return null;
    }

    @Override // gr3
    public final void dispose() {
        gz5 gz5Var;
        Unsafe unsafe;
        long j;
        qz5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof gz5) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = rx.a;
                    j = qz5.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, vld.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof ct5) || ((ct5) v).b() == null) {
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
                    xh6 xh6Var = (xh6) f;
                    Unsafe unsafe2 = rx.a;
                    long j3 = xh6.c;
                    pf9 pf9Var = (pf9) unsafe2.getObjectVolatile(xh6Var, j3);
                    if (pf9Var == null) {
                        pf9Var = new pf9(xh6Var);
                        unsafe2.putObjectVolatile(xh6Var, j3, pf9Var);
                    }
                    pf9 pf9Var2 = pf9Var;
                    while (true) {
                        Unsafe unsafe3 = rx.a;
                        long j4 = xh6.a;
                        gz5Var = this;
                        if (unsafe3.compareAndSwapObject(gz5Var, j4, f, pf9Var2)) {
                            xh6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(gz5Var, j4) != f) {
                            break;
                        } else {
                            this = gz5Var;
                        }
                    }
                    this = gz5Var;
                }
            }
        }
    }

    @Override // ct5
    public final boolean isActive() {
        return true;
    }

    public final qz5 j() {
        qz5 qz5Var = this.d;
        if (qz5Var != null) {
            return qz5Var;
        }
        qv5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // xh6
    public final String toString() {
        return getClass().getSimpleName() + '@' + lb3.a(this) + "[job@" + lb3.a(j()) + ']';
    }
}
