// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class alc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mlc b;

    public /* synthetic */ alc(mlc mlcVar, byte b) {
        this.a = b;
        this.b = mlcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mlc mlcVar = this.b;
        switch (b) {
            case 0:
                mlcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = mlcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (mlcVar.E) {
                        mlcVar.G(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        mlcVar.G(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        mlcVar.G(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        mlcVar.G(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    mlcVar.c = floatValue;
                    mlcVar.y(true);
                    clc clcVar = mlcVar.N;
                    if (clcVar != null) {
                        clcVar.w.invalidate();
                        mlcVar.N.w.k1();
                        mlcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                mlcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                mlcVar.O.onAnimationUpdate(valueAnimator);
                mlcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mlcVar.N.w.k1();
                mlcVar.N.invalidate();
                break;
            default:
                mlcVar.getClass();
                mlcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
