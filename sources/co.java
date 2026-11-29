// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                ioVar.u(co2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ioVar.invalidateSelf();
                break;
            case 1:
                int R0 = hm.R0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                t49 t49Var = ((td5) obj).f;
                t49Var.setColorFilter(new PorterDuffColorFilter(R0, PorterDuff.Mode.SRC_IN));
                brb.F1(t49Var.getDrawable(), R0 & 620756991, true);
                break;
            case 2:
                t06 t06Var = (t06) obj;
                t06Var.A1.a = co2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                t06Var.S0.invalidate();
                break;
            case 3:
                mz7 mz7Var = (mz7) obj;
                mz7Var.q1.a = co2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                mz7Var.J0.invalidate();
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
                p7b p7bVar = (p7b) ((ve8) obj).b;
                p7bVar.m1.setAlpha(animatedFraction);
                p7bVar.q1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    p7bVar.R0(i + i4);
                    p7bVar.m1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
