// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q7f extends r7f {
    public final WindowInsetsAnimation e;

    public q7f(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static r26 e(WindowInsetsAnimation.Bounds bounds) {
        return r26.c(bounds.getUpperBound());
    }

    public static r26 f(WindowInsetsAnimation.Bounds bounds) {
        return r26.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, f7f f7fVar) {
        frameLayout.setWindowInsetsAnimationCallback(new p7f(f7fVar));
    }

    @Override // r7f
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // r7f
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // r7f
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // r7f
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
