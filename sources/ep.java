// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ep(Object obj, int i, int i2, byte b) {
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
                jp jpVar = (jp) obj;
                jpVar.getClass();
                jpVar.u(mr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                jpVar.invalidateSelf();
                break;
            case 1:
                int U0 = cn.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                yi9 yi9Var = ((io5) obj).f;
                yi9Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                d7c.G1(yi9Var.getDrawable(), U0 & 620756991, true);
                break;
            case 2:
                wb6 wb6Var = (wb6) obj;
                wb6Var.p1.a = mr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                wb6Var.G0.invalidate();
                break;
            case 3:
                xc8 xc8Var = (xc8) obj;
                xc8Var.g1.a = mr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                xc8Var.x0.invalidate();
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
                jnb jnbVar = (jnb) ((js8) obj).b;
                jnbVar.l1.setAlpha(animatedFraction);
                jnbVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    jnbVar.M0(i + i4);
                    jnbVar.l1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
