// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cfb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cfb(Object obj, Object obj2, byte b) {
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
                dfb dfbVar = (dfb) obj2;
                r95[] r95VarArr = (r95[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < r95VarArr.length; i++) {
                    dfbVar.c[i] = (dfbVar.d[i] * floatValue) + ((1.0f - floatValue) * dfbVar.e[i]);
                }
                dfbVar.invalidate();
                break;
            case 1:
                rpb rpbVar = (rpb) obj2;
                rpbVar.getClass();
                ((qpb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rpbVar.i();
                break;
            case 2:
                ((View) ((vcd) ((nx8) obj2).b).d.getParent()).invalidate();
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
                lxc lxcVar = (lxc) obj2;
                wtc wtcVar = (wtc) obj;
                wtcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wtcVar.c();
                int i2 = wtcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && lxcVar.S) {
                    lxcVar.R.pause();
                    AnimatorSet animatorSet = lxcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((pyc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((fa7) obj).invalidate();
                break;
            default:
                wyc wycVar = (wyc) obj2;
                wycVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (wycVar.c - r0)) + wycVar.e);
                wycVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (wycVar.d - r0)) + wycVar.f);
                ((ixc) obj).invalidate();
                break;
        }
    }
}
