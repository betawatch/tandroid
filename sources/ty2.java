// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class ty2 extends d2 implements oy2 {
    public static final sy2 b = new sy2(tk2.b, new ry2((byte) 0));

    public ty2() {
        super(tk2.b);
    }

    public void c(qy2 qy2Var, Runnable runnable) {
        wc3.d.c(qy2Var, runnable);
    }

    public boolean d(qy2 qy2Var) {
        return !(this instanceof vdc);
    }

    public ty2 e(int i) {
        iye.a(i);
        return new p76(this, i);
    }

    @Override // d2, qy2
    public final oy2 get(py2 py2Var) {
        oy2 oy2Var;
        py2Var.getClass();
        if (!(py2Var instanceof sy2)) {
            if (tk2.b == py2Var) {
                return this;
            }
            return null;
        }
        sy2 sy2Var = (sy2) py2Var;
        py2 py2Var2 = this.a;
        if ((py2Var2 == sy2Var || sy2Var.b == py2Var2) && (oy2Var = (oy2) sy2Var.a.invoke(this)) != null) {
            return oy2Var;
        }
        return null;
    }

    @Override // d2, qy2
    public final qy2 minusKey(py2 py2Var) {
        py2Var.getClass();
        if (py2Var instanceof sy2) {
            sy2 sy2Var = (sy2) py2Var;
            py2 py2Var2 = this.a;
            if (py2Var2 != sy2Var && sy2Var.b != py2Var2) {
                return this;
            }
            if (((oy2) sy2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (tk2.b != py2Var) {
            return this;
        }
        return c44.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + ra3.a(this);
    }
}
