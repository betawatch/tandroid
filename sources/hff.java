// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hff implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tff b;

    public /* synthetic */ hff(tff tffVar, byte b) {
        this.a = b;
        this.b = tffVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tff tffVar = this.b;
        switch (b) {
            case 0:
                tffVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = tffVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (tffVar.H) {
                        tffVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        tffVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        tffVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        tffVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    tffVar.c = floatValue;
                    tffVar.x(true);
                    jff jffVar = tffVar.Q;
                    if (jffVar != null) {
                        jffVar.w.invalidate();
                        tffVar.Q.w.n1();
                        tffVar.Q.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                tffVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                tffVar.R.onAnimationUpdate(valueAnimator);
                tffVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tffVar.Q.w.n1();
                tffVar.Q.invalidate();
                break;
            default:
                tffVar.getClass();
                tffVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
