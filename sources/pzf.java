// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pzf extends qzf {
    public final WindowInsetsAnimation e;

    public pzf(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static dx5 e(WindowInsetsAnimation.Bounds bounds) {
        return dx5.c(bounds.getUpperBound());
    }

    public static dx5 f(WindowInsetsAnimation.Bounds bounds) {
        return dx5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, ezf ezfVar) {
        frameLayout.setWindowInsetsAnimationCallback(new ozf(ezfVar));
    }

    @Override // qzf
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // qzf
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // qzf
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // qzf
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
