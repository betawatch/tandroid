// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rsc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dtc b;

    public /* synthetic */ rsc(dtc dtcVar, byte b) {
        this.a = b;
        this.b = dtcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dtc dtcVar = this.b;
        switch (b) {
            case 0:
                dtcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = dtcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (dtcVar.E) {
                        dtcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        dtcVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        dtcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        dtcVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    dtcVar.c = floatValue;
                    dtcVar.x(true);
                    tsc tscVar = dtcVar.N;
                    if (tscVar != null) {
                        tscVar.w.invalidate();
                        dtcVar.N.w.m1();
                        dtcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                dtcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                dtcVar.O.onAnimationUpdate(valueAnimator);
                dtcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dtcVar.N.w.m1();
                dtcVar.N.invalidate();
                break;
            default:
                dtcVar.getClass();
                dtcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
