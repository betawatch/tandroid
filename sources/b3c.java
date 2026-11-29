// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b3c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3c b;

    public /* synthetic */ b3c(o3c o3cVar, byte b) {
        this.a = b;
        this.b = o3cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o3c o3cVar = this.b;
        switch (b) {
            case 0:
                o3cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o3cVar.a0 = floatValue;
                srb srbVar = o3cVar.S;
                srbVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                srbVar.setAlpha(floatValue);
                srbVar.setTranslationY((1.0f - floatValue) * (-hm.L(8.0f)));
                o3cVar.b(floatValue);
                int L = hm.L(100.0f) + hm.m + ((int) (hm.L(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) o3cVar.r.getLayoutParams()).topMargin = L;
                View view = o3cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = L;
                }
                o3cVar.h.requestLayout();
                break;
            default:
                o3cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
