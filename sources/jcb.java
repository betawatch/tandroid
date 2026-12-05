// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jcb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jcb(Object obj, Object obj2, byte b) {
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
                lcb lcbVar = (lcb) obj2;
                l75[] l75VarArr = (l75[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < l75VarArr.length; i++) {
                    lcbVar.c[i] = (lcbVar.d[i] * floatValue) + ((1.0f - floatValue) * lcbVar.e[i]);
                }
                lcbVar.invalidate();
                break;
            case 1:
                tmb tmbVar = (tmb) obj2;
                tmbVar.getClass();
                ((smb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tmbVar.i();
                break;
            case 2:
                ((View) ((x9d) ((mc9) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(pl.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-pl.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                ouc oucVar = (ouc) obj2;
                brc brcVar = (brc) obj;
                brcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                brcVar.c();
                int i2 = brcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && oucVar.S) {
                    oucVar.R.pause();
                    AnimatorSet animatorSet = oucVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((rvc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((f87) obj).invalidate();
                break;
            default:
                yvc yvcVar = (yvc) obj2;
                yvcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (yvcVar.c - r0)) + yvcVar.e);
                yvcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (yvcVar.d - r0)) + yvcVar.f);
                ((luc) obj).invalidate();
                break;
        }
    }
}
