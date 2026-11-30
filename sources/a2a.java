// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a2a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y3a b;

    public /* synthetic */ a2a(y3a y3aVar, byte b) {
        this.a = b;
        this.b = y3aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y3a y3aVar = this.b;
        switch (b) {
            case 0:
                y3aVar.getClass();
                y3aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                s2a s2aVar = y3aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y3aVar.setTranslationY((1.0f - floatValue) * gl.M(8.0f));
                View view = y3aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                z62 z62Var = y3aVar.o0;
                if (z62Var != null) {
                    z62Var.setAlpha(floatValue * floatValue);
                }
                s2aVar.setAlpha(floatValue);
                s2aVar.invalidate();
                y3aVar.invalidate();
                break;
            case 2:
                y3aVar.l();
                break;
            default:
                View view2 = y3aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = pqb.v(pqb.v0(pqb.G8, y3aVar.a1), en2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = y3aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                z62 z62Var2 = y3aVar.o0;
                if (z62Var2 != null) {
                    z62Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
