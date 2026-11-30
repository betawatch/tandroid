// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class ay2 extends d2 implements vx2 {
    public static final zx2 b = new zx2(ak2.b, new yx2((byte) 0));

    public ay2() {
        super(ak2.b);
    }

    public void c(xx2 xx2Var, Runnable runnable) {
        cc3.d.c(xx2Var, runnable);
    }

    public boolean d(xx2 xx2Var) {
        return !(this instanceof occ);
    }

    public ay2 e(int i) {
        exe.a(i);
        return new t66(this, i);
    }

    @Override // d2, xx2
    public final vx2 get(wx2 wx2Var) {
        vx2 vx2Var;
        wx2Var.getClass();
        if (!(wx2Var instanceof zx2)) {
            if (ak2.b == wx2Var) {
                return this;
            }
            return null;
        }
        zx2 zx2Var = (zx2) wx2Var;
        wx2 wx2Var2 = this.a;
        if ((wx2Var2 == zx2Var || zx2Var.b == wx2Var2) && (vx2Var = (vx2) zx2Var.a.invoke(this)) != null) {
            return vx2Var;
        }
        return null;
    }

    @Override // d2, xx2
    public final xx2 minusKey(wx2 wx2Var) {
        wx2Var.getClass();
        if (wx2Var instanceof zx2) {
            zx2 zx2Var = (zx2) wx2Var;
            wx2 wx2Var2 = this.a;
            if (wx2Var2 != zx2Var && zx2Var.b != wx2Var2) {
                return this;
            }
            if (((vx2) zx2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (ak2.b != wx2Var) {
            return this;
        }
        return g34.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + x93.a(this);
    }
}
