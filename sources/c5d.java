// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c5d extends d5d {
    public final WindowInsetsAnimation e;

    public c5d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static gs5 e(WindowInsetsAnimation.Bounds bounds) {
        return gs5.c(bounds.getUpperBound());
    }

    public static gs5 f(WindowInsetsAnimation.Bounds bounds) {
        return gs5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, r4d r4dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new b5d(r4dVar));
    }

    @Override // d5d
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // d5d
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // d5d
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // d5d
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
