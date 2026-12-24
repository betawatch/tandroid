// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cwc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ owc b;

    public /* synthetic */ cwc(owc owcVar, byte b) {
        this.a = b;
        this.b = owcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        owc owcVar = this.b;
        switch (b) {
            case 0:
                owcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = owcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (owcVar.E) {
                        owcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        owcVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        owcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        owcVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    owcVar.c = floatValue;
                    owcVar.x(true);
                    ewc ewcVar = owcVar.N;
                    if (ewcVar != null) {
                        ewcVar.w.invalidate();
                        owcVar.N.w.n1();
                        owcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                owcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                owcVar.O.onAnimationUpdate(valueAnimator);
                owcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                owcVar.N.w.n1();
                owcVar.N.invalidate();
                break;
            default:
                owcVar.getClass();
                owcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
