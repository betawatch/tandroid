// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fqc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fqc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(hl.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-hl.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                break;
            case 1:
                zqc zqcVar = (zqc) obj2;
                jnc jncVar = (jnc) obj;
                jncVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jncVar.c();
                int i = jncVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && zqcVar.S) {
                    zqcVar.R.pause();
                    AnimatorSet animatorSet = zqcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 2:
                ((csc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((r12) obj).invalidate();
                break;
            default:
                jsc jscVar = (jsc) obj2;
                jscVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jscVar.c - r0)) + jscVar.e);
                jscVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jscVar.d - r0)) + jscVar.f);
                ((wqc) obj).invalidate();
                break;
        }
    }
}
