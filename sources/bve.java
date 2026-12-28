// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bve implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nve b;

    public /* synthetic */ bve(nve nveVar, byte b) {
        this.a = b;
        this.b = nveVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nve nveVar = this.b;
        switch (b) {
            case 0:
                nveVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nveVar.d0 = floatValue;
                qje qjeVar = nveVar.V;
                qjeVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                qjeVar.setAlpha(floatValue);
                qjeVar.setTranslationY((1.0f - floatValue) * (-nm.M(8.0f)));
                nveVar.b(floatValue);
                int M = nm.M(100.0f) + nm.m + ((int) (nm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) nveVar.r.getLayoutParams()).topMargin = M;
                View view = nveVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                nveVar.h.requestLayout();
                break;
            default:
                nveVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
