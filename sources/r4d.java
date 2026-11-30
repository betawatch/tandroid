// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r4d extends s4d {
    public final WindowInsetsAnimation e;

    public r4d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static lr5 e(WindowInsetsAnimation.Bounds bounds) {
        return lr5.c(bounds.getUpperBound());
    }

    public static lr5 f(WindowInsetsAnimation.Bounds bounds) {
        return lr5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, g4d g4dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new q4d(g4dVar));
    }

    @Override // s4d
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // s4d
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // s4d
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // s4d
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
