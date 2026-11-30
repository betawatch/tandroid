// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bn(Object obj, int i, int i2, byte b) {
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
                gn gnVar = (gn) obj;
                gnVar.getClass();
                gnVar.u(en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                gnVar.invalidateSelf();
                break;
            case 1:
                int S0 = gl.S0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                m49 m49Var = ((xc5) obj).f;
                m49Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                pqb.F1(m49Var.getDrawable(), S0 & 620756991, true);
                break;
            case 2:
                yz5 yz5Var = (yz5) obj;
                yz5Var.u1.a = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                yz5Var.M0.invalidate();
                break;
            case 3:
                az7 az7Var = (az7) obj;
                az7Var.k1.a = en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                az7Var.D0.invalidate();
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
                i7b i7bVar = (i7b) ((le8) obj).b;
                i7bVar.m1.setAlpha(animatedFraction);
                i7bVar.q1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    i7bVar.R0(i + i4);
                    i7bVar.m1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
