// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o2e implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3e b;

    public /* synthetic */ o2e(a3e a3eVar, byte b) {
        this.a = b;
        this.b = a3eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a3e a3eVar = this.b;
        switch (b) {
            case 0:
                a3eVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a3eVar.d0 = floatValue;
                vqd vqdVar = a3eVar.V;
                vqdVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                vqdVar.setAlpha(floatValue);
                vqdVar.setTranslationY((1.0f - floatValue) * (-an.M(8.0f)));
                a3eVar.b(floatValue);
                int M = an.M(100.0f) + an.m + ((int) (an.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) a3eVar.r.getLayoutParams()).topMargin = M;
                View view = a3eVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                a3eVar.h.requestLayout();
                break;
            default:
                a3eVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
