// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bbd extends cbd {
    public final WindowInsetsAnimation e;

    public bbd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static yv5 e(WindowInsetsAnimation.Bounds bounds) {
        return yv5.c(bounds.getUpperBound());
    }

    public static yv5 f(WindowInsetsAnimation.Bounds bounds) {
        return yv5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, qad qadVar) {
        frameLayout.setWindowInsetsAnimationCallback(new abd(qadVar));
    }

    @Override // cbd
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // cbd
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // cbd
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // cbd
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
