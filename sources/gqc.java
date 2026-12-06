// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gqc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tqc b;

    public /* synthetic */ gqc(tqc tqcVar, byte b) {
        this.a = b;
        this.b = tqcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tqc tqcVar = this.b;
        switch (b) {
            case 0:
                tqcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = tqcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (tqcVar.E) {
                        tqcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        tqcVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        tqcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        tqcVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    tqcVar.c = floatValue;
                    tqcVar.x(true);
                    iqc iqcVar = tqcVar.N;
                    if (iqcVar != null) {
                        iqcVar.w.invalidate();
                        tqcVar.N.w.m1();
                        tqcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                tqcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                tqcVar.O.onAnimationUpdate(valueAnimator);
                tqcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tqcVar.N.w.m1();
                tqcVar.N.invalidate();
                break;
            default:
                tqcVar.getClass();
                tqcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
