// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class grf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ srf b;

    public /* synthetic */ grf(srf srfVar, byte b) {
        this.a = b;
        this.b = srfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        srf srfVar = this.b;
        switch (b) {
            case 0:
                srfVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = srfVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (srfVar.H) {
                        srfVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        srfVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        srfVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        srfVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    srfVar.c = floatValue;
                    srfVar.x(true);
                    irf irfVar = srfVar.Q;
                    if (irfVar != null) {
                        irfVar.w.invalidate();
                        srfVar.Q.w.n1();
                        srfVar.Q.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                srfVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                srfVar.R.onAnimationUpdate(valueAnimator);
                srfVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srfVar.Q.w.n1();
                srfVar.Q.invalidate();
                break;
            default:
                srfVar.getClass();
                srfVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
