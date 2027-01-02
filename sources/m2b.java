// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m2b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m2b(Object obj, Object obj2, byte b) {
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
                n2b n2bVar = (n2b) obj2;
                o65[] o65VarArr = (o65[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < o65VarArr.length; i++) {
                    n2bVar.c[i] = (n2bVar.d[i] * floatValue) + ((1.0f - floatValue) * n2bVar.e[i]);
                }
                n2bVar.invalidate();
                break;
            case 1:
                ddb ddbVar = (ddb) obj2;
                ddbVar.getClass();
                ((cdb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ddbVar.r();
                break;
            case 2:
                ((View) ((pag) ((cla) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(pm.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-pm.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                uvf uvfVar = (uvf) obj2;
                isf isfVar = (isf) obj;
                isfVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                isfVar.c();
                int i2 = isfVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && uvfVar.V) {
                    uvfVar.U.pause();
                    AnimatorSet animatorSet = uvfVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((zwf) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((s47) obj).invalidate();
                break;
            default:
                fxf fxfVar = (fxf) obj2;
                fxfVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (fxfVar.c - r0)) + fxfVar.e);
                fxfVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (fxfVar.d - r0)) + fxfVar.f);
                ((rvf) obj).invalidate();
                break;
        }
    }
}
