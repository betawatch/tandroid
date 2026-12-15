// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class add extends bdd {
    public final WindowInsetsAnimation e;

    public add(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static xw5 e(WindowInsetsAnimation.Bounds bounds) {
        return xw5.c(bounds.getUpperBound());
    }

    public static xw5 f(WindowInsetsAnimation.Bounds bounds) {
        return xw5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, pcd pcdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new zcd(pcdVar));
    }

    @Override // bdd
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // bdd
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // bdd
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // bdd
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
