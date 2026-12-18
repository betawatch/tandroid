// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lnd extends mnd {
    public final WindowInsetsAnimation e;

    public lnd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static u16 e(WindowInsetsAnimation.Bounds bounds) {
        return u16.c(bounds.getUpperBound());
    }

    public static u16 f(WindowInsetsAnimation.Bounds bounds) {
        return u16.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, and andVar) {
        frameLayout.setWindowInsetsAnimationCallback(new knd(andVar));
    }

    @Override // mnd
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // mnd
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // mnd
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // mnd
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
