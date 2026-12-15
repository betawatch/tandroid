// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o8a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ naa b;

    public /* synthetic */ o8a(naa naaVar, byte b) {
        this.a = b;
        this.b = naaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        naa naaVar = this.b;
        switch (b) {
            case 0:
                naaVar.getClass();
                naaVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                g9a g9aVar = naaVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                naaVar.setTranslationY((1.0f - floatValue) * bm.M(8.0f));
                View view = naaVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                n82 n82Var = naaVar.o0;
                if (n82Var != null) {
                    n82Var.setAlpha(floatValue * floatValue);
                }
                g9aVar.setAlpha(floatValue);
                g9aVar.invalidate();
                naaVar.invalidate();
                break;
            case 2:
                naaVar.l();
                break;
            default:
                View view2 = naaVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = eyb.s(eyb.u0(eyb.A8, naaVar.a1), hp2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = naaVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                n82 n82Var2 = naaVar.o0;
                if (n82Var2 != null) {
                    n82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
