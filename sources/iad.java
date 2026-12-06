// default package

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class iad extends jad {
    public final WindowInsetsAnimation e;

    public iad(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static uu5 e(WindowInsetsAnimation.Bounds bounds) {
        return uu5.c(bounds.getUpperBound());
    }

    public static uu5 f(WindowInsetsAnimation.Bounds bounds) {
        return uu5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, x9d x9dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new had(x9dVar));
    }

    @Override // jad
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // jad
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // jad
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // jad
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
