// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class uad extends tad {
    public static final zad r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = zad.h(null, windowInsets);
    }

    public uad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar, windowInsets);
    }

    @Override // qad, wad
    public uu5 f(int i) {
        return uu5.c(this.c.getInsets(xad.a(i)));
    }

    @Override // qad, wad
    public uu5 g(int i) {
        return uu5.c(this.c.getInsetsIgnoringVisibility(xad.a(i)));
    }

    @Override // qad, wad
    public boolean p(int i) {
        return this.c.isVisible(xad.a(i));
    }

    @Override // qad, wad
    public final void d(View view) {
    }
}
