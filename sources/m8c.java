// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m8c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z8c b;

    public /* synthetic */ m8c(z8c z8cVar, byte b) {
        this.a = b;
        this.b = z8cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z8c z8cVar = this.b;
        switch (b) {
            case 0:
                z8cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z8cVar.a0 = floatValue;
                dxb dxbVar = z8cVar.S;
                dxbVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                dxbVar.setAlpha(floatValue);
                dxbVar.setTranslationY((1.0f - floatValue) * (-bm.M(8.0f)));
                z8cVar.b(floatValue);
                int M = bm.M(100.0f) + bm.m + ((int) (bm.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) z8cVar.r.getLayoutParams()).topMargin = M;
                View view = z8cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                z8cVar.h.requestLayout();
                break;
            default:
                z8cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
