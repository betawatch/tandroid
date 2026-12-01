// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class boc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ boc(View view, View view2) {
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
                ((View) ((i7d) ((wm8) obj2).b).d.getParent()).invalidate();
                break;
            case 1:
                View view = (View) obj;
                View view2 = (View) obj2;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(gl.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-gl.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                break;
            case 2:
                csc cscVar = (csc) obj2;
                noc nocVar = (noc) obj;
                nocVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nocVar.c();
                int i = nocVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && cscVar.S) {
                    cscVar.R.pause();
                    AnimatorSet animatorSet = cscVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 3:
                ((ftc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((b77) obj).invalidate();
                break;
            default:
                mtc mtcVar = (mtc) obj2;
                mtcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (mtcVar.c - r0)) + mtcVar.e);
                mtcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (mtcVar.d - r0)) + mtcVar.f);
                ((zrc) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ boc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
