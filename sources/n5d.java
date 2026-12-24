// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n5d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z5d b;

    public /* synthetic */ n5d(z5d z5dVar, byte b) {
        this.a = b;
        this.b = z5dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z5d z5dVar = this.b;
        switch (b) {
            case 0:
                z5dVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = z5dVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (z5dVar.H) {
                        z5dVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        z5dVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        z5dVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        z5dVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    z5dVar.c = floatValue;
                    z5dVar.x(true);
                    p5d p5dVar = z5dVar.Q;
                    if (p5dVar != null) {
                        p5dVar.w.invalidate();
                        z5dVar.Q.w.n1();
                        z5dVar.Q.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                z5dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                z5dVar.R.onAnimationUpdate(valueAnimator);
                z5dVar.Q.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z5dVar.Q.w.n1();
                z5dVar.Q.invalidate();
                break;
            default:
                z5dVar.getClass();
                z5dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
