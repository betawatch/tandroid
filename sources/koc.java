// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class koc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ woc b;

    public /* synthetic */ koc(woc wocVar, byte b) {
        this.a = b;
        this.b = wocVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        woc wocVar = this.b;
        switch (b) {
            case 0:
                wocVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = wocVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (wocVar.E) {
                        wocVar.E(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        wocVar.E(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        wocVar.E(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        wocVar.E(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    wocVar.c = floatValue;
                    wocVar.w(true);
                    moc mocVar = wocVar.N;
                    if (mocVar != null) {
                        mocVar.w.invalidate();
                        wocVar.N.w.m1();
                        wocVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                wocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                wocVar.O.onAnimationUpdate(valueAnimator);
                wocVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wocVar.N.w.m1();
                wocVar.N.invalidate();
                break;
            default:
                wocVar.getClass();
                wocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
