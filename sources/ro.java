// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                woVar.u(im2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                woVar.invalidateSelf();
                break;
            case 1:
                int U0 = pm.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                p39 p39Var = ((zd5) obj).f;
                p39Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                eve.G1(p39Var.getDrawable(), U0 & 620756991, true);
                break;
            case 2:
                g06 g06Var = (g06) obj;
                g06Var.p1.a = im2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                g06Var.G0.invalidate();
                break;
            case 3:
                q08 q08Var = (q08) obj;
                q08Var.g1.a = im2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                q08Var.x0.invalidate();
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
                i2b i2bVar = (i2b) ((ye8) obj).b;
                i2bVar.l1.setAlpha(animatedFraction);
                i2bVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    i2bVar.M0(i + i4);
                    i2bVar.l1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
