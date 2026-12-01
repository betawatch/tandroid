// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class o7d extends p7d {
    public final WindowInsetsAnimation e;

    public o7d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static kt5 e(WindowInsetsAnimation.Bounds bounds) {
        return kt5.c(bounds.getUpperBound());
    }

    public static kt5 f(WindowInsetsAnimation.Bounds bounds) {
        return kt5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, d7d d7dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new n7d(d7dVar));
    }

    @Override // p7d
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // p7d
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // p7d
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // p7d
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
