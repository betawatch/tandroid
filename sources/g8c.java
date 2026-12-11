// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g8c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8c b;

    public /* synthetic */ g8c(s8c s8cVar, byte b) {
        this.a = b;
        this.b = s8cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s8c s8cVar = this.b;
        switch (b) {
            case 0:
                s8cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s8cVar.a0 = floatValue;
                zwb zwbVar = s8cVar.S;
                zwbVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                zwbVar.setAlpha(floatValue);
                zwbVar.setTranslationY((1.0f - floatValue) * (-am.M(8.0f)));
                s8cVar.b(floatValue);
                int M = am.M(100.0f) + am.m + ((int) (am.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) s8cVar.r.getLayoutParams()).topMargin = M;
                View view = s8cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                s8cVar.h.requestLayout();
                break;
            default:
                s8cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
