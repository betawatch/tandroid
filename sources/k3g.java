// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k3g extends l3g {
    public final WindowInsetsAnimation e;

    public k3g(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static ex5 e(WindowInsetsAnimation.Bounds bounds) {
        return ex5.c(bounds.getUpperBound());
    }

    public static ex5 f(WindowInsetsAnimation.Bounds bounds) {
        return ex5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, y2g y2gVar) {
        frameLayout.setWindowInsetsAnimationCallback(new j3g(y2gVar));
    }

    @Override // l3g
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // l3g
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // l3g
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // l3g
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
