// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rod extends sod {
    public final WindowInsetsAnimation e;

    public rod(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static x26 e(WindowInsetsAnimation.Bounds bounds) {
        return x26.c(bounds.getUpperBound());
    }

    public static x26 f(WindowInsetsAnimation.Bounds bounds) {
        return x26.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, fod fodVar) {
        frameLayout.setWindowInsetsAnimationCallback(new qod(fodVar));
    }

    @Override // sod
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // sod
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // sod
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // sod
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
