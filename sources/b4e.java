// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b4e implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n4e b;

    public /* synthetic */ b4e(n4e n4eVar, byte b) {
        this.a = b;
        this.b = n4eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n4e n4eVar = this.b;
        switch (b) {
            case 0:
                n4eVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n4eVar.d0 = floatValue;
                esd esdVar = n4eVar.V;
                esdVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                esdVar.setAlpha(floatValue);
                esdVar.setTranslationY((1.0f - floatValue) * (-an.M(8.0f)));
                n4eVar.b(floatValue);
                int M = an.M(100.0f) + an.m + ((int) (an.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) n4eVar.r.getLayoutParams()).topMargin = M;
                View view = n4eVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                n4eVar.h.requestLayout();
                break;
            default:
                n4eVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
