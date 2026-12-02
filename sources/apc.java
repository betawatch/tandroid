// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class apc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ apc(View view, View view2) {
        this.a = (byte) 1;
        this.b = view;
        this.c = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((View) ((i8d) ((yc9) obj2).b).d.getParent()).invalidate();
                break;
            case 1:
                View view = (View) obj;
                View view2 = (View) obj2;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(ol.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-ol.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                break;
            case 2:
                zsc zscVar = (zsc) obj2;
                mpc mpcVar = (mpc) obj;
                mpcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mpcVar.c();
                int i = mpcVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && zscVar.S) {
                    zscVar.R.pause();
                    AnimatorSet animatorSet = zscVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 3:
                ((cuc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((u77) obj).invalidate();
                break;
            default:
                juc jucVar = (juc) obj2;
                jucVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jucVar.c - r0)) + jucVar.e);
                jucVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jucVar.d - r0)) + jucVar.f);
                ((wsc) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ apc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
