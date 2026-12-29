// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ejf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjf b;

    public /* synthetic */ ejf(qjf qjfVar, byte b) {
        this.a = b;
        this.b = qjfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qjf qjfVar = this.b;
        switch (b) {
            case 0:
                qjfVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = qjfVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (qjfVar.H) {
                        qjfVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        qjfVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        qjfVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        qjfVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    qjfVar.c = floatValue;
                    qjfVar.x(true);
                    gjf gjfVar = qjfVar.Q;
                    if (gjfVar != null) {
                        gjfVar.w.invalidate();
                        qjfVar.Q.w.n1();
                        qjfVar.Q.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                qjfVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                qjfVar.R.onAnimationUpdate(valueAnimator);
                qjfVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qjfVar.Q.w.n1();
                qjfVar.Q.invalidate();
                break;
            default:
                qjfVar.getClass();
                qjfVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
