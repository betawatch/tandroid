// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kac implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wac b;

    public /* synthetic */ kac(wac wacVar, byte b) {
        this.a = b;
        this.b = wacVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wac wacVar = this.b;
        switch (b) {
            case 0:
                wacVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wacVar.a0 = floatValue;
                wyb wybVar = wacVar.S;
                wybVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                wybVar.setAlpha(floatValue);
                wybVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                wacVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) wacVar.r.getLayoutParams()).topMargin = M;
                View view = wacVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                wacVar.h.requestLayout();
                break;
            default:
                wacVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
