// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ co(Object obj, int i, int i2, byte b) {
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
                io ioVar = (io) obj;
                ioVar.getClass();
                ioVar.u(hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ioVar.invalidateSelf();
                break;
            case 1:
                int T0 = bm.T0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                hb9 hb9Var = ((ki5) obj).f;
                hb9Var.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.SRC_IN));
                eyb.F1(hb9Var.getDrawable(), T0 & 620756991, true);
                break;
            case 2:
                k56 k56Var = (k56) obj;
                k56Var.l1.a = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                k56Var.D0.invalidate();
                break;
            case 3:
                s58 s58Var = (s58) obj;
                s58Var.b1.a = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                s58Var.u0.invalidate();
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
                qeb qebVar = (qeb) ((dl8) obj).b;
                qebVar.i1.setAlpha(animatedFraction);
                qebVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    qebVar.L0(i + i4);
                    qebVar.i1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
