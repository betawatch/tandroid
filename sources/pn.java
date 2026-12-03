// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pn(Object obj, int i, int i2, byte b) {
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
                un unVar = (un) obj;
                unVar.getClass();
                unVar.u(mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                unVar.invalidateSelf();
                break;
            case 1:
                int S0 = pl.S0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                o79 o79Var = ((vf5) obj).f;
                o79Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                wtb.F1(o79Var.getDrawable(), S0 & 620756991, true);
                break;
            case 2:
                u26 u26Var = (u26) obj;
                u26Var.E1.a = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                u26Var.W0.invalidate();
                break;
            case 3:
                c28 c28Var = (c28) obj;
                c28Var.u1.a = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                c28Var.N0.invalidate();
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
                nab nabVar = (nab) ((oh8) obj).b;
                nabVar.i1.setAlpha(animatedFraction);
                nabVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    nabVar.L0(i + i4);
                    nabVar.i1.setTranslationY(i4);
                    break;
                }
                break;
        }
    }
}
