// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p6f implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b7f b;

    public /* synthetic */ p6f(b7f b7fVar, byte b) {
        this.a = b;
        this.b = b7fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b7f b7fVar = this.b;
        switch (b) {
            case 0:
                b7fVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b7fVar.d0 = floatValue;
                pve pveVar = b7fVar.V;
                pveVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                pveVar.setAlpha(floatValue);
                pveVar.setTranslationY((1.0f - floatValue) * (-pm.M(8.0f)));
                b7fVar.b(floatValue);
                int M = pm.M(100.0f) + pm.m + ((int) (pm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) b7fVar.r.getLayoutParams()).topMargin = M;
                View view = b7fVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                b7fVar.h.requestLayout();
                break;
            default:
                b7fVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
