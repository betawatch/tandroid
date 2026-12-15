// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iac implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uac b;

    public /* synthetic */ iac(uac uacVar, byte b) {
        this.a = b;
        this.b = uacVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uac uacVar = this.b;
        switch (b) {
            case 0:
                uacVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uacVar.a0 = floatValue;
                uyb uybVar = uacVar.S;
                uybVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                uybVar.setAlpha(floatValue);
                uybVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                uacVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) uacVar.r.getLayoutParams()).topMargin = M;
                View view = uacVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                uacVar.h.requestLayout();
                break;
            default:
                uacVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
