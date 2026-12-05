// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cad extends dad {
    public final WindowInsetsAnimation e;

    public cad(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static nu5 e(WindowInsetsAnimation.Bounds bounds) {
        return nu5.c(bounds.getUpperBound());
    }

    public static nu5 f(WindowInsetsAnimation.Bounds bounds) {
        return nu5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, r9d r9dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new bad(r9dVar));
    }

    @Override // dad
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // dad
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // dad
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // dad
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
