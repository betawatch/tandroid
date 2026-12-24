// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kgd extends lgd {
    public final WindowInsetsAnimation e;

    public kgd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static hx5 e(WindowInsetsAnimation.Bounds bounds) {
        return hx5.c(bounds.getUpperBound());
    }

    public static hx5 f(WindowInsetsAnimation.Bounds bounds) {
        return hx5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, yfd yfdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new jgd(yfdVar));
    }

    @Override // lgd
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // lgd
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // lgd
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // lgd
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
