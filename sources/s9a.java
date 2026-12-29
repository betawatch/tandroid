// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class s9a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qba b;

    public /* synthetic */ s9a(qba qbaVar, byte b) {
        this.a = b;
        this.b = qbaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qba qbaVar = this.b;
        switch (b) {
            case 0:
                qbaVar.getClass();
                qbaVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                laa laaVar = qbaVar.e0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qbaVar.setTranslationY((1.0f - floatValue) * nm.M(8.0f));
                View view = qbaVar.q0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                h82 h82Var = qbaVar.r0;
                if (h82Var != null) {
                    h82Var.setAlpha(floatValue * floatValue);
                }
                laaVar.setAlpha(floatValue);
                laaVar.invalidate();
                qbaVar.invalidate();
                break;
            case 2:
                qbaVar.k();
                break;
            default:
                View view2 = qbaVar.x0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = yle.s(yle.u0(yle.A8, qbaVar.d1), so2.p(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = qbaVar.q0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                h82 h82Var2 = qbaVar.r0;
                if (h82Var2 != null) {
                    h82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
