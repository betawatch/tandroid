// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ co(Object obj, int i, int i2, byte b) {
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
                io ioVar = (io) obj;
                ioVar.getClass();
                ioVar.u(fp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ioVar.invalidateSelf();
                break;
            case 1:
                int U0 = bm.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                fd9 fd9Var = ((xi5) obj).f;
                fd9Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                p0c.F1(fd9Var.getDrawable(), U0 & 620756991, true);
                break;
            case 2:
                y56 y56Var = (y56) obj;
                y56Var.m1.a = fp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                y56Var.D0.invalidate();
                break;
            case 3:
                l78 l78Var = (l78) obj;
                l78Var.d1.a = fp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                l78Var.u0.invalidate();
                break;
            case 4:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i3 = ScrollSlidingTextTabStrip.q0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scrollSlidingTextTabStrip.a0 = i2 * floatValue;
                scrollSlidingTextTabStrip.b0 = i * floatValue;
                scrollSlidingTextTabStrip.a.invalidate();
                scrollSlidingTextTabStrip.invalidate();
                break;
            default:
                float animatedFraction = valueAnimator.getAnimatedFraction();
                ngb ngbVar = (ngb) ((wm8) obj).b;
                ngbVar.i1.setAlpha(animatedFraction);
                ngbVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    ngbVar.M0(i + i4);
                    ngbVar.i1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
