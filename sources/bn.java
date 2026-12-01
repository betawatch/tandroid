// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                gnVar.u(yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                gnVar.invalidateSelf();
                break;
            case 1:
                int S0 = gl.S0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                u69 u69Var = ((af5) obj).f;
                u69Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                ctb.F1(u69Var.getDrawable(), S0 & 620756991, true);
                break;
            case 2:
                z16 z16Var = (z16) obj;
                z16Var.A1.a = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                z16Var.S0.invalidate();
                break;
            case 3:
                l18 l18Var = (l18) obj;
                l18Var.q1.a = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                l18Var.J0.invalidate();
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
                t9b t9bVar = (t9b) ((xg8) obj).b;
                t9bVar.i1.setAlpha(animatedFraction);
                t9bVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    t9bVar.L0(i + i4);
                    t9bVar.i1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
