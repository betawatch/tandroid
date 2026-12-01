// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d5c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5c b;

    public /* synthetic */ d5c(q5c q5cVar, byte b) {
        this.a = b;
        this.b = q5cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q5c q5cVar = this.b;
        switch (b) {
            case 0:
                q5cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q5cVar.a0 = floatValue;
                stb stbVar = q5cVar.S;
                stbVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                stbVar.setAlpha(floatValue);
                stbVar.setTranslationY((1.0f - floatValue) * (-gl.M(8.0f)));
                q5cVar.b(floatValue);
                int M = gl.M(100.0f) + gl.m + ((int) (gl.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) q5cVar.r.getLayoutParams()).topMargin = M;
                View view = q5cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                q5cVar.h.requestLayout();
                break;
            default:
                q5cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
