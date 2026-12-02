// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
                w69 w69Var = ((ze5) obj).f;
                w69Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                etb.F1(w69Var.getDrawable(), S0 & 620756991, true);
                break;
            case 2:
                y16 y16Var = (y16) obj;
                y16Var.A1.a = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                y16Var.S0.invalidate();
                break;
            case 3:
                m18 m18Var = (m18) obj;
                m18Var.q1.a = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                m18Var.J0.invalidate();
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
                u9b u9bVar = (u9b) ((yg8) obj).b;
                u9bVar.i1.setAlpha(animatedFraction);
                u9bVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    u9bVar.L0(i + i4);
                    u9bVar.i1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
