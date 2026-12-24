// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class aqd extends bqd {
    public final WindowInsetsAnimation e;

    public aqd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static b36 e(WindowInsetsAnimation.Bounds bounds) {
        return b36.c(bounds.getUpperBound());
    }

    public static b36 f(WindowInsetsAnimation.Bounds bounds) {
        return b36.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, ppd ppdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new zpd(ppdVar));
    }

    @Override // bqd
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // bqd
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // bqd
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // bqd
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
