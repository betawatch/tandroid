// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class njc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zjc b;

    public /* synthetic */ njc(zjc zjcVar, byte b) {
        this.a = b;
        this.b = zjcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zjc zjcVar = this.b;
        switch (b) {
            case 0:
                zjcVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zjcVar.d0 = floatValue;
                t7c t7cVar = zjcVar.V;
                t7cVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                t7cVar.setAlpha(floatValue);
                t7cVar.setTranslationY((1.0f - floatValue) * (-cn.M(8.0f)));
                zjcVar.b(floatValue);
                int M = cn.M(100.0f) + cn.m + ((int) (cn.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) zjcVar.r.getLayoutParams()).topMargin = M;
                View view = zjcVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                zjcVar.h.requestLayout();
                break;
            default:
                zjcVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
