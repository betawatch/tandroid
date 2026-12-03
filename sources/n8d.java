// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class n8d extends o8d {
    public final WindowInsetsAnimation e;

    public n8d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static fu5 e(WindowInsetsAnimation.Bounds bounds) {
        return fu5.c(bounds.getUpperBound());
    }

    public static fu5 f(WindowInsetsAnimation.Bounds bounds) {
        return fu5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, c8d c8dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new m8d(c8dVar));
    }

    @Override // o8d
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // o8d
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // o8d
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // o8d
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
