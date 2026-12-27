// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sga implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;

    public /* synthetic */ sga(pia piaVar, byte b) {
        this.a = b;
        this.b = piaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.getClass();
                piaVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                kha khaVar = piaVar.e0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                piaVar.setTranslationY((1.0f - floatValue) * an.M(8.0f));
                View view = piaVar.q0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                fa2 fa2Var = piaVar.r0;
                if (fa2Var != null) {
                    fa2Var.setAlpha(floatValue * floatValue);
                }
                khaVar.setAlpha(floatValue);
                khaVar.invalidate();
                piaVar.invalidate();
                break;
            case 2:
                piaVar.k();
                break;
            default:
                View view2 = piaVar.x0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = fqd.s(fqd.u0(fqd.A8, piaVar.d1), fr2.p(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = piaVar.q0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                fa2 fa2Var2 = piaVar.r0;
                if (fa2Var2 != null) {
                    fa2Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
