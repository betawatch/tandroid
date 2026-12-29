// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ueb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ueb(Object obj, Object obj2, byte b) {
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
                veb vebVar = (veb) obj2;
                eb5[] eb5VarArr = (eb5[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < eb5VarArr.length; i++) {
                    vebVar.c[i] = (vebVar.d[i] * floatValue) + ((1.0f - floatValue) * vebVar.e[i]);
                }
                vebVar.invalidate();
                break;
            case 1:
                wpb wpbVar = (wpb) obj2;
                wpbVar.getClass();
                ((vpb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wpbVar.i();
                break;
            case 2:
                ((View) ((e3g) ((whe) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(nm.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-nm.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                tnf tnfVar = (tnf) obj2;
                gkf gkfVar = (gkf) obj;
                gkfVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gkfVar.c();
                int i2 = gkfVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && tnfVar.V) {
                    tnfVar.U.pause();
                    AnimatorSet animatorSet = tnfVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((yof) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((fb7) obj).invalidate();
                break;
            default:
                epf epfVar = (epf) obj2;
                epfVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (epfVar.c - r0)) + epfVar.e);
                epfVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (epfVar.d - r0)) + epfVar.f);
                ((qnf) obj).invalidate();
                break;
        }
    }
}
