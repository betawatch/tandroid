// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class e23 extends c2 implements z13 {
    public static final d23 b = new d23(qr5.a, new c23((byte) 0));

    public e23() {
        super(qr5.a);
    }

    public void d(b23 b23Var, Runnable runnable) {
        bh3.d.d(b23Var, runnable);
    }

    public boolean e(b23 b23Var) {
        return !(this instanceof nbe);
    }

    public e23 f(int i) {
        tyg.a(i);
        return new jh6(this, i);
    }

    @Override // c2, b23
    public final z13 get(a23 a23Var) {
        z13 z13Var;
        a23Var.getClass();
        if (!(a23Var instanceof d23)) {
            if (qr5.a == a23Var) {
                return this;
            }
            return null;
        }
        d23 d23Var = (d23) a23Var;
        a23 a23Var2 = this.a;
        if ((a23Var2 == d23Var || d23Var.b == a23Var2) && (z13Var = (z13) d23Var.a.invoke(this)) != null) {
            return z13Var;
        }
        return null;
    }

    @Override // c2, b23
    public final b23 minusKey(a23 a23Var) {
        a23Var.getClass();
        if (a23Var instanceof d23) {
            d23 d23Var = (d23) a23Var;
            a23 a23Var2 = this.a;
            if (a23Var2 != d23Var && d23Var.b != a23Var2) {
                return this;
            }
            if (((z13) d23Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (qr5.a != a23Var) {
            return this;
        }
        return o94.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + he3.a(this);
    }
}
