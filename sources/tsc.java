// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tsc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ftc b;

    public /* synthetic */ tsc(ftc ftcVar, byte b) {
        this.a = b;
        this.b = ftcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ftc ftcVar = this.b;
        switch (b) {
            case 0:
                ftcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = ftcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (ftcVar.E) {
                        ftcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        ftcVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        ftcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        ftcVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    ftcVar.c = floatValue;
                    ftcVar.x(true);
                    vsc vscVar = ftcVar.N;
                    if (vscVar != null) {
                        vscVar.w.invalidate();
                        ftcVar.N.w.m1();
                        ftcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                ftcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                ftcVar.O.onAnimationUpdate(valueAnimator);
                ftcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ftcVar.N.w.m1();
                ftcVar.N.invalidate();
                break;
            default:
                ftcVar.getClass();
                ftcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
