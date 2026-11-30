// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class j6d extends k6d {
    public final WindowInsetsAnimation e;

    public j6d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static os5 e(WindowInsetsAnimation.Bounds bounds) {
        return os5.c(bounds.getUpperBound());
    }

    public static os5 f(WindowInsetsAnimation.Bounds bounds) {
        return os5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, y5d y5dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new i6d(y5dVar));
    }

    @Override // k6d
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // k6d
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // k6d
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // k6d
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
