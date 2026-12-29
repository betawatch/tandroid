// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class eye implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rye b;

    public /* synthetic */ eye(rye ryeVar, byte b) {
        this.a = b;
        this.b = ryeVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rye ryeVar = this.b;
        switch (b) {
            case 0:
                ryeVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ryeVar.d0 = floatValue;
                ome omeVar = ryeVar.V;
                omeVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                omeVar.setAlpha(floatValue);
                omeVar.setTranslationY((1.0f - floatValue) * (-nm.M(8.0f)));
                ryeVar.b(floatValue);
                int M = nm.M(100.0f) + nm.m + ((int) (nm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) ryeVar.r.getLayoutParams()).topMargin = M;
                View view = ryeVar.I;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                ryeVar.h.requestLayout();
                break;
            default:
                ryeVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
