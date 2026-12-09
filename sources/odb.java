// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class odb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ odb(Object obj, Object obj2, byte b) {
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
                pdb pdbVar = (pdb) obj2;
                w85[] w85VarArr = (w85[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < w85VarArr.length; i++) {
                    pdbVar.c[i] = (pdbVar.d[i] * floatValue) + ((1.0f - floatValue) * pdbVar.e[i]);
                }
                pdbVar.invalidate();
                break;
            case 1:
                xnb xnbVar = (xnb) obj2;
                xnbVar.getClass();
                ((wnb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xnbVar.i();
                break;
            case 2:
                ((View) ((wad) ((dk9) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(bm.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-bm.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                ovc ovcVar = (ovc) obj2;
                bsc bscVar = (bsc) obj;
                bscVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bscVar.c();
                int i2 = bscVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && ovcVar.S) {
                    ovcVar.R.pause();
                    AnimatorSet animatorSet = ovcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((swc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((q97) obj).invalidate();
                break;
            default:
                zwc zwcVar = (zwc) obj2;
                zwcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (zwcVar.c - r0)) + zwcVar.e);
                zwcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (zwcVar.d - r0)) + zwcVar.f);
                ((kvc) obj).invalidate();
                break;
        }
    }
}
