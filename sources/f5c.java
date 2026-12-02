// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s5c b;

    public /* synthetic */ f5c(s5c s5cVar, byte b) {
        this.a = b;
        this.b = s5cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s5c s5cVar = this.b;
        switch (b) {
            case 0:
                s5cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s5cVar.a0 = floatValue;
                utb utbVar = s5cVar.S;
                utbVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                utbVar.setAlpha(floatValue);
                utbVar.setTranslationY((1.0f - floatValue) * (-gl.M(8.0f)));
                s5cVar.b(floatValue);
                int M = gl.M(100.0f) + gl.m + ((int) (gl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) s5cVar.r.getLayoutParams()).topMargin = M;
                View view = s5cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                s5cVar.h.requestLayout();
                break;
            default:
                s5cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
