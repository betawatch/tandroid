// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class irf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ urf b;

    public /* synthetic */ irf(urf urfVar, byte b) {
        this.a = b;
        this.b = urfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        urf urfVar = this.b;
        switch (b) {
            case 0:
                urfVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = urfVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (urfVar.H) {
                        urfVar.D(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        urfVar.D(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        urfVar.D(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        urfVar.D(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    urfVar.c = floatValue;
                    urfVar.v(true);
                    krf krfVar = urfVar.Q;
                    if (krfVar != null) {
                        krfVar.w.invalidate();
                        urfVar.Q.w.n1();
                        urfVar.Q.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                urfVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                urfVar.R.onAnimationUpdate(valueAnimator);
                urfVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urfVar.Q.w.n1();
                urfVar.Q.invalidate();
                break;
            default:
                urfVar.getClass();
                urfVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
