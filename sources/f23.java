// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class f23 extends c2 implements a23 {
    public static final e23 b = new e23(sr5.a, new d23((byte) 0));

    public f23() {
        super(sr5.a);
    }

    public void d(c23 c23Var, Runnable runnable) {
        ch3.d.d(c23Var, runnable);
    }

    public boolean e(c23 c23Var) {
        return !(this instanceof zce);
    }

    public f23 f(int i) {
        h0h.a(i);
        return new lh6(this, i);
    }

    @Override // c2, c23
    public final a23 get(b23 b23Var) {
        a23 a23Var;
        b23Var.getClass();
        if (!(b23Var instanceof e23)) {
            if (sr5.a == b23Var) {
                return this;
            }
            return null;
        }
        e23 e23Var = (e23) b23Var;
        b23 b23Var2 = this.a;
        if ((b23Var2 == e23Var || e23Var.b == b23Var2) && (a23Var = (a23) e23Var.a.invoke(this)) != null) {
            return a23Var;
        }
        return null;
    }

    @Override // c2, c23
    public final c23 minusKey(b23 b23Var) {
        b23Var.getClass();
        if (b23Var instanceof e23) {
            e23 e23Var = (e23) b23Var;
            b23 b23Var2 = this.a;
            if (b23Var2 != e23Var && e23Var.b != b23Var2) {
                return this;
            }
            if (((a23) e23Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (sr5.a != b23Var) {
            return this;
        }
        return p94.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + ie3.a(this);
    }
}
