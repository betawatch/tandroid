// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h3a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f5a b;

    public /* synthetic */ h3a(f5a f5aVar, byte b) {
        this.a = b;
        this.b = f5aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f5a f5aVar = this.b;
        switch (b) {
            case 0:
                f5aVar.getClass();
                f5aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                z3a z3aVar = f5aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f5aVar.setTranslationY((1.0f - floatValue) * hl.M(8.0f));
                View view = f5aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                a72 a72Var = f5aVar.o0;
                if (a72Var != null) {
                    a72Var.setAlpha(floatValue * floatValue);
                }
                z3aVar.setAlpha(floatValue);
                z3aVar.invalidate();
                f5aVar.invalidate();
                break;
            case 2:
                f5aVar.l();
                break;
            default:
                View view2 = f5aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = xrb.v(xrb.v0(xrb.G8, f5aVar.a1), fn2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = f5aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                a72 a72Var2 = f5aVar.o0;
                if (a72Var2 != null) {
                    a72Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
