// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cn(Object obj, int i, int i2, byte b) {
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
                hn hnVar = (hn) obj;
                hnVar.getClass();
                hnVar.u(fn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                hnVar.invalidateSelf();
                break;
            case 1:
                int S0 = hl.S0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                s59 s59Var = ((be5) obj).f;
                s59Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                xrb.F1(s59Var.getDrawable(), S0 & 620756991, true);
                break;
            case 2:
                b16 b16Var = (b16) obj;
                b16Var.A1.a = fn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                b16Var.S0.invalidate();
                break;
            case 3:
                h08 h08Var = (h08) obj;
                h08Var.q1.a = fn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                h08Var.J0.invalidate();
                break;
            case 4:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i3 = ScrollSlidingTextTabStrip.p0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scrollSlidingTextTabStrip.a0 = i2 * floatValue;
                scrollSlidingTextTabStrip.b0 = i * floatValue;
                scrollSlidingTextTabStrip.a.invalidate();
                scrollSlidingTextTabStrip.invalidate();
                break;
            default:
                float animatedFraction = valueAnimator.getAnimatedFraction();
                p8b p8bVar = (p8b) ((tf8) obj).b;
                p8bVar.m1.setAlpha(animatedFraction);
                p8bVar.q1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    p8bVar.R0(i + i4);
                    p8bVar.m1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
