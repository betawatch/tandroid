// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q8a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ paa b;

    public /* synthetic */ q8a(paa paaVar, byte b) {
        this.a = b;
        this.b = paaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        paa paaVar = this.b;
        switch (b) {
            case 0:
                paaVar.getClass();
                paaVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                i9a i9aVar = paaVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                paaVar.setTranslationY((1.0f - floatValue) * bm.M(8.0f));
                View view = paaVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                n82 n82Var = paaVar.o0;
                if (n82Var != null) {
                    n82Var.setAlpha(floatValue * floatValue);
                }
                i9aVar.setAlpha(floatValue);
                i9aVar.invalidate();
                paaVar.invalidate();
                break;
            case 2:
                paaVar.l();
                break;
            default:
                View view2 = paaVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = gyb.s(gyb.u0(gyb.A8, paaVar.a1), hp2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = paaVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                n82 n82Var2 = paaVar.o0;
                if (n82Var2 != null) {
                    n82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
