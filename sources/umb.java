// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class umb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ umb(Object obj, Object obj2, byte b) {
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
                vmb vmbVar = (vmb) obj2;
                fe5[] fe5VarArr = (fe5[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < fe5VarArr.length; i++) {
                    vmbVar.c[i] = (vmbVar.d[i] * floatValue) + ((1.0f - floatValue) * vmbVar.e[i]);
                }
                vmbVar.invalidate();
                break;
            case 1:
                qxb qxbVar = (qxb) obj2;
                qxbVar.getClass();
                ((pxb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qxbVar.i();
                break;
            case 2:
                ((View) ((gnd) ((d99) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(cm.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-cm.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                u7d u7dVar = (u7d) obj2;
                e4d e4dVar = (e4d) obj;
                e4dVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                e4dVar.c();
                int i2 = e4dVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && u7dVar.V) {
                    u7dVar.U.pause();
                    AnimatorSet animatorSet = u7dVar.T;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((y8d) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((uf7) obj).invalidate();
                break;
            default:
                f9d f9dVar = (f9d) obj2;
                f9dVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f9dVar.c - r0)) + f9dVar.e);
                f9dVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f9dVar.d - r0)) + f9dVar.f);
                ((r7d) obj).invalidate();
                break;
        }
    }
}
