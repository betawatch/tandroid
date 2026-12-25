// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class c4d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o4d b;

    public /* synthetic */ c4d(o4d o4dVar, byte b) {
        this.a = b;
        this.b = o4dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o4d o4dVar = this.b;
        switch (b) {
            case 0:
                o4dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = o4dVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (o4dVar.H) {
                        o4dVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        o4dVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        o4dVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        o4dVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    o4dVar.c = floatValue;
                    o4dVar.x(true);
                    e4d e4dVar = o4dVar.Q;
                    if (e4dVar != null) {
                        e4dVar.w.invalidate();
                        o4dVar.Q.w.n1();
                        o4dVar.Q.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                o4dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                o4dVar.R.onAnimationUpdate(valueAnimator);
                o4dVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4dVar.Q.w.n1();
                o4dVar.Q.invalidate();
                break;
            default:
                o4dVar.getClass();
                o4dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
