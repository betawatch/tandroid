// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class imc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ umc b;

    public /* synthetic */ imc(umc umcVar, byte b) {
        this.a = b;
        this.b = umcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        umc umcVar = this.b;
        switch (b) {
            case 0:
                umcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = umcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (umcVar.E) {
                        umcVar.G(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        umcVar.G(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        umcVar.G(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        umcVar.G(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    umcVar.c = floatValue;
                    umcVar.y(true);
                    kmc kmcVar = umcVar.N;
                    if (kmcVar != null) {
                        kmcVar.w.invalidate();
                        umcVar.N.w.k1();
                        umcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                umcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                umcVar.O.onAnimationUpdate(valueAnimator);
                umcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                umcVar.N.w.k1();
                umcVar.N.invalidate();
                break;
            default:
                umcVar.getClass();
                umcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
