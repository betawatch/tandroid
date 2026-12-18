// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kga implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iia b;

    public /* synthetic */ kga(iia iiaVar, byte b) {
        this.a = b;
        this.b = iiaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iia iiaVar = this.b;
        switch (b) {
            case 0:
                iiaVar.getClass();
                iiaVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                cha chaVar = iiaVar.e0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iiaVar.setTranslationY((1.0f - floatValue) * cm.M(8.0f));
                View view = iiaVar.q0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                q92 q92Var = iiaVar.r0;
                if (q92Var != null) {
                    q92Var.setAlpha(floatValue * floatValue);
                }
                chaVar.setAlpha(floatValue);
                chaVar.invalidate();
                iiaVar.invalidate();
                break;
            case 2:
                iiaVar.k();
                break;
            default:
                View view2 = iiaVar.x0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = j6c.s(j6c.u0(j6c.A8, iiaVar.d1), lq2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = iiaVar.q0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                q92 q92Var2 = iiaVar.r0;
                if (q92Var2 != null) {
                    q92Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
