// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                uoVar.u(so2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                uoVar.invalidateSelf();
                break;
            case 1:
                int U0 = nm.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                lc9 lc9Var = ((ui5) obj).f;
                lc9Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                yle.G1(lc9Var.getDrawable(), U0 & 620756991, true);
                break;
            case 2:
                u56 u56Var = (u56) obj;
                u56Var.p1.a = so2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                u56Var.G0.invalidate();
                break;
            case 3:
                q78 q78Var = (q78) obj;
                q78Var.g1.a = so2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                q78Var.x0.invalidate();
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
                meb mebVar = (meb) ((nm8) obj).b;
                mebVar.l1.setAlpha(animatedFraction);
                mebVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    mebVar.M0(i + i4);
                    mebVar.l1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
