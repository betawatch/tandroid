// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ro(Object obj, int i, int i2, byte b) {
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
                wo woVar = (wo) obj;
                woVar.getClass();
                woVar.u(en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                woVar.invalidateSelf();
                break;
            case 1:
                int U0 = pm.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                d79 d79Var = ((vf5) obj).f;
                d79Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                ave.G1(d79Var.getDrawable(), U0 & 620756991, true);
                break;
            case 2:
                j26 j26Var = (j26) obj;
                j26Var.p1.a = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                j26Var.G0.invalidate();
                break;
            case 3:
                g38 g38Var = (g38) obj;
                g38Var.g1.a = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                g38Var.x0.invalidate();
                break;
            case 4:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i3 = ScrollSlidingTextTabStrip.t0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scrollSlidingTextTabStrip.d0 = i2 * floatValue;
                scrollSlidingTextTabStrip.e0 = i * floatValue;
                scrollSlidingTextTabStrip.a.invalidate();
                scrollSlidingTextTabStrip.invalidate();
                break;
            default:
                float animatedFraction = valueAnimator.getAnimatedFraction();
                l7b l7bVar = (l7b) ((sh8) obj).b;
                l7bVar.l1.setAlpha(animatedFraction);
                l7bVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    l7bVar.M0(i + i4);
                    l7bVar.l1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
