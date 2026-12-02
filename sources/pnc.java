// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pnc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boc b;

    public /* synthetic */ pnc(boc bocVar, byte b) {
        this.a = b;
        this.b = bocVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boc bocVar = this.b;
        switch (b) {
            case 0:
                bocVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = bocVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (bocVar.E) {
                        bocVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        bocVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        bocVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        bocVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    bocVar.c = floatValue;
                    bocVar.x(true);
                    rnc rncVar = bocVar.N;
                    if (rncVar != null) {
                        rncVar.w.invalidate();
                        bocVar.N.w.l1();
                        bocVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                bocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                bocVar.O.onAnimationUpdate(valueAnimator);
                bocVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bocVar.N.w.l1();
                bocVar.N.invalidate();
                break;
            default:
                bocVar.getClass();
                bocVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
