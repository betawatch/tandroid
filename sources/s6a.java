// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class s6a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r8a b;

    public /* synthetic */ s6a(r8a r8aVar, byte b) {
        this.a = b;
        this.b = r8aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r8a r8aVar = this.b;
        switch (b) {
            case 0:
                r8aVar.getClass();
                r8aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                l7a l7aVar = r8aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r8aVar.setTranslationY((1.0f - floatValue) * ul.M(8.0f));
                View view = r8aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                m82 m82Var = r8aVar.o0;
                if (m82Var != null) {
                    m82Var.setAlpha(floatValue * floatValue);
                }
                l7aVar.setAlpha(floatValue);
                l7aVar.invalidate();
                r8aVar.invalidate();
                break;
            case 2:
                r8aVar.l();
                break;
            default:
                View view2 = r8aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = svb.v(svb.w0(svb.G8, r8aVar.a1), qo2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = r8aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                m82 m82Var2 = r8aVar.o0;
                if (m82Var2 != null) {
                    m82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
