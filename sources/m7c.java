// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m7c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7c b;

    public /* synthetic */ m7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                z7cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z7cVar.a0 = floatValue;
                bwb bwbVar = z7cVar.S;
                bwbVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                bwbVar.setAlpha(floatValue);
                bwbVar.setTranslationY((1.0f - floatValue) * (-pl.M(8.0f)));
                z7cVar.b(floatValue);
                int M = pl.M(100.0f) + pl.m + ((int) (pl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) z7cVar.r.getLayoutParams()).topMargin = M;
                View view = z7cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                z7cVar.h.requestLayout();
                break;
            default:
                z7cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
