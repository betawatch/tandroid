// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sw0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ sw0(vx0 vx0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = vx0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = vx0Var.R;
                paint.setColor(mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                vx0Var.F();
                vx0Var.f.invalidate();
                pw pwVar = vx0Var.Z0;
                if (pwVar != null) {
                    pwVar.b(pl.B(paint.getColor()) <= 0.721f, false);
                    vx0Var.Z0.setBackgroundColor(paint.getColor());
                }
                vx0Var.K();
                break;
            default:
                vx0Var.T = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                vx0Var.h();
                break;
        }
    }
}
