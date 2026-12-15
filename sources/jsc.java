// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jsc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vsc b;

    public /* synthetic */ jsc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                vscVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = vscVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (vscVar.E) {
                        vscVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        vscVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        vscVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        vscVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    vscVar.c = floatValue;
                    vscVar.x(true);
                    lsc lscVar = vscVar.N;
                    if (lscVar != null) {
                        lscVar.w.invalidate();
                        vscVar.N.w.m1();
                        vscVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                vscVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                vscVar.O.onAnimationUpdate(valueAnimator);
                vscVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vscVar.N.w.m1();
                vscVar.N.invalidate();
                break;
            default:
                vscVar.getClass();
                vscVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
