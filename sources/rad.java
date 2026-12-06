// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class rad extends qad {
    public uu5 n;

    public rad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar, windowInsets);
        this.n = null;
    }

    @Override // wad
    public zad b() {
        return zad.h(null, this.c.consumeStableInsets());
    }

    @Override // wad
    public zad c() {
        return zad.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // wad
    public final uu5 i() {
        uu5 uu5Var = this.n;
        if (uu5Var != null) {
            return uu5Var;
        }
        WindowInsets windowInsets = this.c;
        uu5 b = uu5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // wad
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // wad
    public void s(uu5 uu5Var) {
        this.n = uu5Var;
    }
}
