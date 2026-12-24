// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                jpVar.u(or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                jpVar.invalidateSelf();
                break;
            case 1:
                int U0 = cn.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                yj9 yj9Var = ((mo5) obj).f;
                yj9Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                l8c.G1(yj9Var.getDrawable(), U0 & 620756991, true);
                break;
            case 2:
                zb6 zb6Var = (zb6) obj;
                zb6Var.p1.a = or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                zb6Var.G0.invalidate();
                break;
            case 3:
                xd8 xd8Var = (xd8) obj;
                xd8Var.g1.a = or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                xd8Var.x0.invalidate();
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
                iob iobVar = (iob) ((jt8) obj).b;
                iobVar.l1.setAlpha(animatedFraction);
                iobVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    iobVar.M0(i + i4);
                    iobVar.l1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
