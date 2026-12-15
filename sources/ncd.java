// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ncd extends ocd {
    public final WindowInsetsAnimation e;

    public ncd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static sw5 e(WindowInsetsAnimation.Bounds bounds) {
        return sw5.c(bounds.getUpperBound());
    }

    public static sw5 f(WindowInsetsAnimation.Bounds bounds) {
        return sw5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, ccd ccdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new mcd(ccdVar));
    }

    @Override // ocd
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // ocd
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // ocd
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // ocd
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
