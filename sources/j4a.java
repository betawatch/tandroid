// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j4a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6a b;

    public /* synthetic */ j4a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                h6aVar.getClass();
                h6aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                b5a b5aVar = h6aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.setTranslationY((1.0f - floatValue) * gl.M(8.0f));
                View view = h6aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                u72 u72Var = h6aVar.o0;
                if (u72Var != null) {
                    u72Var.setAlpha(floatValue * floatValue);
                }
                b5aVar.setAlpha(floatValue);
                b5aVar.invalidate();
                h6aVar.invalidate();
                break;
            case 2:
                h6aVar.l();
                break;
            default:
                View view2 = h6aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = ctb.v(ctb.v0(ctb.G8, h6aVar.a1), yn2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = h6aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                u72 u72Var2 = h6aVar.o0;
                if (u72Var2 != null) {
                    u72Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
