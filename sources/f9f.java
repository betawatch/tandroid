// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f9f extends g9f {
    public final WindowInsetsAnimation e;

    public f9f(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static t26 e(WindowInsetsAnimation.Bounds bounds) {
        return t26.c(bounds.getUpperBound());
    }

    public static t26 f(WindowInsetsAnimation.Bounds bounds) {
        return t26.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, u8f u8fVar) {
        frameLayout.setWindowInsetsAnimationCallback(new e9f(u8fVar));
    }

    @Override // g9f
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // g9f
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // g9f
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // g9f
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
