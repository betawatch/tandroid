// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ po(Object obj, int i, int i2, byte b) {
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
                uo uoVar = (uo) obj;
                uoVar.getClass();
                uoVar.u(ro2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                uoVar.invalidateSelf();
                break;
            case 1:
                int U0 = nm.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                sa9 sa9Var = ((si5) obj).f;
                sa9Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                aje.G1(sa9Var.getDrawable(), U0 & 620756991, true);
                break;
            case 2:
                t56 t56Var = (t56) obj;
                t56Var.p1.a = ro2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                t56Var.G0.invalidate();
                break;
            case 3:
                y58 y58Var = (y58) obj;
                y58Var.g1.a = ro2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                y58Var.x0.invalidate();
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
                tcb tcbVar = (tcb) ((vk8) obj).b;
                tcbVar.l1.setAlpha(animatedFraction);
                tcbVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    tcbVar.M0(i + i4);
                    tcbVar.l1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
