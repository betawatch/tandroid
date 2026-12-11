// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jdb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jdb(Object obj, Object obj2, byte b) {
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
                kdb kdbVar = (kdb) obj2;
                v85[] v85VarArr = (v85[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < v85VarArr.length; i++) {
                    kdbVar.c[i] = (kdbVar.d[i] * floatValue) + ((1.0f - floatValue) * kdbVar.e[i]);
                }
                kdbVar.invalidate();
                break;
            case 1:
                tnb tnbVar = (tnb) obj2;
                tnbVar.getClass();
                ((snb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tnbVar.i();
                break;
            case 2:
                ((View) ((oad) ((uj9) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(am.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-am.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                evc evcVar = (evc) obj2;
                rrc rrcVar = (rrc) obj;
                rrcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                rrcVar.c();
                int i2 = rrcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && evcVar.S) {
                    evcVar.R.pause();
                    AnimatorSet animatorSet = evcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((jwc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((d97) obj).invalidate();
                break;
            default:
                qwc qwcVar = (qwc) obj2;
                qwcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (qwcVar.c - r0)) + qwcVar.e);
                qwcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (qwcVar.d - r0)) + qwcVar.f);
                ((bvc) obj).invalidate();
                break;
        }
    }
}
