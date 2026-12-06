// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class tad extends sad {
    public uu5 o;
    public uu5 p;
    public uu5 q;

    public tad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // wad
    public uu5 h() {
        uu5 uu5Var = this.p;
        if (uu5Var != null) {
            return uu5Var;
        }
        uu5 c = uu5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // wad
    public uu5 j() {
        uu5 uu5Var = this.o;
        if (uu5Var != null) {
            return uu5Var;
        }
        uu5 c = uu5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // wad
    public uu5 l() {
        uu5 uu5Var = this.q;
        if (uu5Var != null) {
            return uu5Var;
        }
        uu5 c = uu5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // qad, wad
    public zad m(int i, int i2, int i3, int i4) {
        return zad.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // rad, wad
    public void s(uu5 uu5Var) {
    }
}
