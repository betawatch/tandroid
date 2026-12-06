// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f8c b;

    public /* synthetic */ s7c(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                f8cVar.b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f8cVar.a0 = floatValue;
                iwb iwbVar = f8cVar.S;
                iwbVar.setVisibility(floatValue > 0.0f ? 0 : 8);
                iwbVar.setAlpha(floatValue);
                iwbVar.setTranslationY((1.0f - floatValue) * (-ul.M(8.0f)));
                f8cVar.b(floatValue);
                int M = ul.M(100.0f) + ul.m + ((int) (ul.M(36.0f) * floatValue));
                ((FrameLayout.LayoutParams) f8cVar.r.getLayoutParams()).topMargin = M;
                View view = f8cVar.F;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = M;
                }
                f8cVar.h.requestLayout();
                break;
            default:
                f8cVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
