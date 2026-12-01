// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lnc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnc b;

    public /* synthetic */ lnc(xnc xncVar, byte b) {
        this.a = b;
        this.b = xncVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xnc xncVar = this.b;
        switch (b) {
            case 0:
                xncVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = xncVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (xncVar.E) {
                        xncVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        xncVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        xncVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        xncVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    xncVar.c = floatValue;
                    xncVar.x(true);
                    nnc nncVar = xncVar.N;
                    if (nncVar != null) {
                        nncVar.w.invalidate();
                        xncVar.N.w.l1();
                        xncVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                xncVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                xncVar.O.onAnimationUpdate(valueAnimator);
                xncVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xncVar.N.w.l1();
                xncVar.N.invalidate();
                break;
            default:
                xncVar.getClass();
                xncVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
