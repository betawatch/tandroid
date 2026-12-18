// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tic implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fjc b;

    public /* synthetic */ tic(fjc fjcVar, byte b) {
        this.a = b;
        this.b = fjcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fjc fjcVar = this.b;
        switch (b) {
            case 0:
                fjcVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fjcVar.d0 = floatValue;
                a7c a7cVar = fjcVar.V;
                a7cVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                a7cVar.setAlpha(floatValue);
                a7cVar.setTranslationY((1.0f - floatValue) * (-cm.M(8.0f)));
                fjcVar.b(floatValue);
                int M = cm.M(100.0f) + cm.m + ((int) (cm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) fjcVar.r.getLayoutParams()).topMargin = M;
                View view = fjcVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                fjcVar.h.requestLayout();
                break;
            default:
                fjcVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
