// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class m8d extends n8d {
    public final WindowInsetsAnimation e;

    public m8d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static gu5 e(WindowInsetsAnimation.Bounds bounds) {
        return gu5.c(bounds.getUpperBound());
    }

    public static gu5 f(WindowInsetsAnimation.Bounds bounds) {
        return gu5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, b8d b8dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new l8d(b8dVar));
    }

    @Override // n8d
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // n8d
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // n8d
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // n8d
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
