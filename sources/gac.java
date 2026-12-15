// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gac implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sac b;

    public /* synthetic */ gac(sac sacVar, byte b) {
        this.a = b;
        this.b = sacVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sac sacVar = this.b;
        switch (b) {
            case 0:
                sacVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sacVar.a0 = floatValue;
                syb sybVar = sacVar.S;
                sybVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                sybVar.setAlpha(floatValue);
                sybVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                sacVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) sacVar.r.getLayoutParams()).topMargin = M;
                View view = sacVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                sacVar.h.requestLayout();
                break;
            default:
                sacVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
