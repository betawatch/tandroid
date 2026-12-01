// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class foc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ foc(View view, View view2) {
        this.a = (byte) 1;
        this.b = view;
        this.c = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((View) ((j7d) ((xm8) obj2).b).d.getParent()).invalidate();
                break;
            case 1:
                View view = (View) obj;
                View view2 = (View) obj2;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(gl.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-gl.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                break;
            case 2:
                esc escVar = (esc) obj2;
                roc rocVar = (roc) obj;
                rocVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                rocVar.c();
                int i = rocVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && escVar.S) {
                    escVar.R.pause();
                    AnimatorSet animatorSet = escVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 3:
                ((htc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((a77) obj).invalidate();
                break;
            default:
                otc otcVar = (otc) obj2;
                otcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (otcVar.c - r0)) + otcVar.e);
                otcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (otcVar.d - r0)) + otcVar.f);
                ((bsc) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ foc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
