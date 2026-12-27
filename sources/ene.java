// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ene implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qne b;

    public /* synthetic */ ene(qne qneVar, byte b) {
        this.a = b;
        this.b = qneVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qne qneVar = this.b;
        switch (b) {
            case 0:
                qneVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = qneVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (qneVar.H) {
                        qneVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        qneVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        qneVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        qneVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    qneVar.c = floatValue;
                    qneVar.w(true);
                    gne gneVar = qneVar.Q;
                    if (gneVar != null) {
                        gneVar.w.invalidate();
                        qneVar.Q.w.n1();
                        qneVar.Q.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                qneVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                qneVar.R.onAnimationUpdate(valueAnimator);
                qneVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qneVar.Q.w.n1();
                qneVar.Q.invalidate();
                break;
            default:
                qneVar.getClass();
                qneVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
