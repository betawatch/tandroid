// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tad extends uad {
    public final WindowInsetsAnimation e;

    public tad(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static xv5 e(WindowInsetsAnimation.Bounds bounds) {
        return xv5.c(bounds.getUpperBound());
    }

    public static xv5 f(WindowInsetsAnimation.Bounds bounds) {
        return xv5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, iad iadVar) {
        frameLayout.setWindowInsetsAnimationCallback(new sad(iadVar));
    }

    @Override // uad
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // uad
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // uad
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // uad
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
