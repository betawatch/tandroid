// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bo(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ho hoVar = (ho) obj;
                hoVar.getClass();
                hoVar.u(vo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                hoVar.invalidateSelf();
                break;
            case 1:
                int T0 = am.T0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                ca9 ca9Var = ((mh5) obj).f;
                ca9Var.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.SRC_IN));
                jwb.H1(ca9Var.getDrawable(), T0 & 620756991, true);
                break;
            case 2:
                l46 l46Var = (l46) obj;
                l46Var.k1.a = vo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                l46Var.C0.invalidate();
                break;
            case 3:
                m48 m48Var = (m48) obj;
                m48Var.a1.a = vo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                m48Var.t0.invalidate();
                break;
            case 4:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i3 = ScrollSlidingTextTabStrip.q0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scrollSlidingTextTabStrip.a0 = i2 * floatValue;
                scrollSlidingTextTabStrip.b0 = i * floatValue;
                scrollSlidingTextTabStrip.a.invalidate();
                scrollSlidingTextTabStrip.invalidate();
                break;
            default:
                float animatedFraction = valueAnimator.getAnimatedFraction();
                adb adbVar = (adb) ((zj8) obj).b;
                adbVar.i1.setAlpha(animatedFraction);
                adbVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    adbVar.L0(i + i4);
                    adbVar.i1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
