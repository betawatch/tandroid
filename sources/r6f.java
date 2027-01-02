// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r6f implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7f b;

    public /* synthetic */ r6f(d7f d7fVar, byte b) {
        this.a = b;
        this.b = d7fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d7f d7fVar = this.b;
        switch (b) {
            case 0:
                d7fVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d7fVar.d0 = floatValue;
                tve tveVar = d7fVar.V;
                tveVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                tveVar.setAlpha(floatValue);
                tveVar.setTranslationY((1.0f - floatValue) * (-pm.M(8.0f)));
                d7fVar.b(floatValue);
                int M = pm.M(100.0f) + pm.m + ((int) (pm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) d7fVar.r.getLayoutParams()).topMargin = M;
                View view = d7fVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                d7fVar.h.requestLayout();
                break;
            default:
                d7fVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
