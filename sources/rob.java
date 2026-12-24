// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rob implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rob(Object obj, Object obj2, byte b) {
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
                sob sobVar = (sob) obj2;
                of5[] of5VarArr = (of5[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < of5VarArr.length; i++) {
                    sobVar.c[i] = (sobVar.d[i] * floatValue) + ((1.0f - floatValue) * sobVar.e[i]);
                }
                sobVar.invalidate();
                break;
            case 1:
                tzb tzbVar = (tzb) obj2;
                tzbVar.getClass();
                ((szb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tzbVar.i();
                break;
            case 2:
                ((View) ((vpd) ((r39) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(cn.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-cn.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                gad gadVar = (gad) obj2;
                o6d o6dVar = (o6d) obj;
                o6dVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                o6dVar.c();
                int i2 = o6dVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && gadVar.V) {
                    gadVar.U.pause();
                    AnimatorSet animatorSet = gadVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((kbd) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((hh7) obj).invalidate();
                break;
            default:
                rbd rbdVar = (rbd) obj2;
                rbdVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (rbdVar.c - r0)) + rbdVar.e);
                rbdVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (rbdVar.d - r0)) + rbdVar.f);
                ((dad) obj).invalidate();
                break;
        }
    }
}
