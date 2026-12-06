// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class un implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ un(Object obj, int i, int i2, byte b) {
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
                zn znVar = (zn) obj;
                znVar.getClass();
                znVar.u(qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                znVar.invalidateSelf();
                break;
            case 1:
                int S0 = ul.S0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                g99 g99Var = ((ig5) obj).f;
                g99Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                svb.H1(g99Var.getDrawable(), S0 & 620756991, true);
                break;
            case 2:
                i36 i36Var = (i36) obj;
                i36Var.k1.a = qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                i36Var.C0.invalidate();
                break;
            case 3:
                q38 q38Var = (q38) obj;
                q38Var.a1.a = qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                q38Var.t0.invalidate();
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
                icb icbVar = (icb) ((dj8) obj).b;
                icbVar.i1.setAlpha(animatedFraction);
                icbVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    icbVar.L0(i + i4);
                    icbVar.i1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
