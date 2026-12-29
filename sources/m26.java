// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class m26 extends ml6 implements us3, zv5 {
    public w26 d;

    @Override // zv5
    public final kw7 b() {
        return null;
    }

    @Override // us3
    public final void dispose() {
        m26 m26Var;
        Unsafe unsafe;
        long j;
        w26 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof m26) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = ny.a;
                    j = w26.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, ogg.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof zv5) || ((zv5) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof ck9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    ml6 ml6Var = (ml6) f;
                    Unsafe unsafe2 = ny.a;
                    long j3 = ml6.c;
                    ck9 ck9Var = (ck9) unsafe2.getObjectVolatile(ml6Var, j3);
                    if (ck9Var == null) {
                        ck9Var = new ck9(ml6Var);
                        unsafe2.putObjectVolatile(ml6Var, j3, ck9Var);
                    }
                    ck9 ck9Var2 = ck9Var;
                    while (true) {
                        Unsafe unsafe3 = ny.a;
                        long j4 = ml6.a;
                        m26Var = this;
                        if (unsafe3.compareAndSwapObject(m26Var, j4, f, ck9Var2)) {
                            ml6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(m26Var, j4) != f) {
                            break;
                        } else {
                            this = m26Var;
                        }
                    }
                    this = m26Var;
                }
            }
        }
    }

    @Override // zv5
    public final boolean isActive() {
        return true;
    }

    public final w26 j() {
        w26 w26Var = this.d;
        if (w26Var != null) {
            return w26Var;
        }
        vy5.f("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // ml6
    public final String toString() {
        return getClass().getSimpleName() + '@' + mb3.a(this) + "[job@" + mb3.a(j()) + ']';
    }
}
