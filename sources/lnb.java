// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lnb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lnb(Object obj, Object obj2, byte b) {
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
                mnb mnbVar = (mnb) obj2;
                ef5[] ef5VarArr = (ef5[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < ef5VarArr.length; i++) {
                    mnbVar.c[i] = (mnbVar.d[i] * floatValue) + ((1.0f - floatValue) * mnbVar.e[i]);
                }
                mnbVar.invalidate();
                break;
            case 1:
                fyb fybVar = (fyb) obj2;
                fybVar.getClass();
                ((eyb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fybVar.i();
                break;
            case 2:
                ((View) ((l7f) ((qr8) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(an.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-an.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                xre xreVar = (xre) obj2;
                foe foeVar = (foe) obj;
                foeVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                foeVar.c();
                int i2 = foeVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && xreVar.V) {
                    xreVar.U.pause();
                    AnimatorSet animatorSet = xreVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((dte) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((jg7) obj).invalidate();
                break;
            default:
                kte kteVar = (kte) obj2;
                kteVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (kteVar.c - r0)) + kteVar.e);
                kteVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (kteVar.d - r0)) + kteVar.f);
                ((ure) obj).invalidate();
                break;
        }
    }
}
