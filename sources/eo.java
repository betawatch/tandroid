// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eo(Object obj, int i, int i2, byte b) {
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
                jo joVar = (jo) obj;
                joVar.getClass();
                joVar.u(lq2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                joVar.invalidateSelf();
                break;
            case 1:
                int T0 = cm.T0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                ei9 ei9Var = ((fn5) obj).f;
                ei9Var.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.SRC_IN));
                j6c.F1(ei9Var.getDrawable(), T0 & 620756991, true);
                break;
            case 2:
                ra6 ra6Var = (ra6) obj;
                ra6Var.o1.a = lq2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ra6Var.G0.invalidate();
                break;
            case 3:
                ic8 ic8Var = (ic8) obj;
                ic8Var.e1.a = lq2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ic8Var.x0.invalidate();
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
                lmb lmbVar = (lmb) ((wr8) obj).b;
                lmbVar.l1.setAlpha(animatedFraction);
                lmbVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    lmbVar.L0(i + i4);
                    lmbVar.l1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
