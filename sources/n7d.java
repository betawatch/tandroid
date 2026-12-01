// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n7d extends o7d {
    public final WindowInsetsAnimation e;

    public n7d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static lt5 e(WindowInsetsAnimation.Bounds bounds) {
        return lt5.c(bounds.getUpperBound());
    }

    public static lt5 f(WindowInsetsAnimation.Bounds bounds) {
        return lt5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, c7d c7dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new m7d(c7dVar));
    }

    @Override // o7d
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // o7d
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // o7d
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // o7d
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
