// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cp(Object obj, int i, int i2, byte b) {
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
                hp hpVar = (hp) obj;
                hpVar.getClass();
                hpVar.u(fr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                hpVar.invalidateSelf();
                break;
            case 1:
                int U0 = an.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                ti9 ti9Var = ((bo5) obj).f;
                ti9Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                fqd.G1(ti9Var.getDrawable(), U0 & 620756991, true);
                break;
            case 2:
                pb6 pb6Var = (pb6) obj;
                pb6Var.p1.a = fr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                pb6Var.G0.invalidate();
                break;
            case 3:
                sc8 sc8Var = (sc8) obj;
                sc8Var.g1.a = fr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                sc8Var.x0.invalidate();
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
                cnb cnbVar = (cnb) ((fs8) obj).b;
                cnbVar.l1.setAlpha(animatedFraction);
                cnbVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    cnbVar.M0(i + i4);
                    cnbVar.l1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
