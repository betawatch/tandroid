// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class kz2 extends c2 implements fz2 {
    public static final jz2 b = new jz2(dm5.b, new iz2((byte) 0));

    public kz2() {
        super(dm5.b);
    }

    public void d(hz2 hz2Var, Runnable runnable) {
        he3.d.d(hz2Var, runnable);
    }

    public boolean e(hz2 hz2Var) {
        return !(this instanceof r3f);
    }

    public kz2 f(int i) {
        xqh.a(i);
        return new hb6(this, i);
    }

    @Override // c2, hz2
    public final fz2 get(gz2 gz2Var) {
        fz2 fz2Var;
        gz2Var.getClass();
        if (!(gz2Var instanceof jz2)) {
            if (dm5.b == gz2Var) {
                return this;
            }
            return null;
        }
        jz2 jz2Var = (jz2) gz2Var;
        gz2 gz2Var2 = this.a;
        if ((gz2Var2 == jz2Var || jz2Var.b == gz2Var2) && (fz2Var = (fz2) jz2Var.a.invoke(this)) != null) {
            return fz2Var;
        }
        return null;
    }

    @Override // c2, hz2
    public final hz2 minusKey(gz2 gz2Var) {
        gz2Var.getClass();
        if (gz2Var instanceof jz2) {
            jz2 jz2Var = (jz2) gz2Var;
            gz2 gz2Var2 = this.a;
            if (gz2Var2 != jz2Var && jz2Var.b != gz2Var2) {
                return this;
            }
            if (((fz2) jz2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (dm5.b != gz2Var) {
            return this;
        }
        return z54.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + lb3.a(this);
    }
}
