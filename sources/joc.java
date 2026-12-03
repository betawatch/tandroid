// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class joc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ voc b;

    public /* synthetic */ joc(voc vocVar, byte b) {
        this.a = b;
        this.b = vocVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        voc vocVar = this.b;
        switch (b) {
            case 0:
                vocVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = vocVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (vocVar.E) {
                        vocVar.E(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        vocVar.E(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        vocVar.E(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        vocVar.E(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    vocVar.c = floatValue;
                    vocVar.w(true);
                    loc locVar = vocVar.N;
                    if (locVar != null) {
                        locVar.w.invalidate();
                        vocVar.N.w.m1();
                        vocVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                vocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                vocVar.O.onAnimationUpdate(valueAnimator);
                vocVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vocVar.N.w.m1();
                vocVar.N.invalidate();
                break;
            default:
                vocVar.getClass();
                vocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
