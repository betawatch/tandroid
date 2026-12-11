// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qqc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ crc b;

    public /* synthetic */ qqc(crc crcVar, byte b) {
        this.a = b;
        this.b = crcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        crc crcVar = this.b;
        switch (b) {
            case 0:
                crcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = crcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (crcVar.E) {
                        crcVar.D(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        crcVar.D(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        crcVar.D(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        crcVar.D(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    crcVar.c = floatValue;
                    crcVar.v(true);
                    sqc sqcVar = crcVar.N;
                    if (sqcVar != null) {
                        sqcVar.w.invalidate();
                        crcVar.N.w.m1();
                        crcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                crcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                crcVar.O.onAnimationUpdate(valueAnimator);
                crcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                crcVar.N.w.m1();
                crcVar.N.invalidate();
                break;
            default:
                crcVar.getClass();
                crcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
