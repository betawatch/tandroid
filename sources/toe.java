// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class toe implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fpe b;

    public /* synthetic */ toe(fpe fpeVar, byte b) {
        this.a = b;
        this.b = fpeVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fpe fpeVar = this.b;
        switch (b) {
            case 0:
                fpeVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = fpeVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (fpeVar.H) {
                        fpeVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        fpeVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        fpeVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        fpeVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    fpeVar.c = floatValue;
                    fpeVar.w(true);
                    voe voeVar = fpeVar.Q;
                    if (voeVar != null) {
                        voeVar.w.invalidate();
                        fpeVar.Q.w.n1();
                        fpeVar.Q.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                fpeVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                fpeVar.R.onAnimationUpdate(valueAnimator);
                fpeVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpeVar.Q.w.n1();
                fpeVar.Q.invalidate();
                break;
            default:
                fpeVar.getClass();
                fpeVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
