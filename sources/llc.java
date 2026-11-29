// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class llc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xlc b;

    public /* synthetic */ llc(xlc xlcVar, byte b) {
        this.a = b;
        this.b = xlcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xlc xlcVar = this.b;
        switch (b) {
            case 0:
                xlcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = xlcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (xlcVar.E) {
                        xlcVar.G(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        xlcVar.G(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        xlcVar.G(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        xlcVar.G(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    xlcVar.c = floatValue;
                    xlcVar.y(true);
                    nlc nlcVar = xlcVar.N;
                    if (nlcVar != null) {
                        nlcVar.w.invalidate();
                        xlcVar.N.w.j1();
                        xlcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                xlcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                xlcVar.O.onAnimationUpdate(valueAnimator);
                xlcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xlcVar.N.w.j1();
                xlcVar.N.invalidate();
                break;
            default:
                xlcVar.getClass();
                xlcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
