// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;

    public /* synthetic */ hz9(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.getClass();
                d1aVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                zz9 zz9Var = d1aVar.e0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d1aVar.setTranslationY((1.0f - floatValue) * pm.M(8.0f));
                View view = d1aVar.q0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                m62 m62Var = d1aVar.r0;
                if (m62Var != null) {
                    m62Var.setAlpha(floatValue * floatValue);
                }
                zz9Var.setAlpha(floatValue);
                zz9Var.invalidate();
                d1aVar.invalidate();
                break;
            case 2:
                d1aVar.k();
                break;
            default:
                View view2 = d1aVar.x0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = eve.s(eve.u0(eve.A8, d1aVar.d1), im2.p(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = d1aVar.q0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                m62 m62Var2 = d1aVar.r0;
                if (m62Var2 != null) {
                    m62Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
