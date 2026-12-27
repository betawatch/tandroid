// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ky0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ ky0(nz0 nz0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = nz0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = nz0Var.U;
                paint.setColor(gr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                nz0Var.F();
                nz0Var.f.invalidate();
                zx zxVar = nz0Var.c1;
                if (zxVar != null) {
                    zxVar.b(an.B(paint.getColor()) <= 0.721f, false);
                    nz0Var.c1.setBackgroundColor(paint.getColor());
                }
                nz0Var.K();
                break;
            default:
                nz0Var.W = gr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                nz0Var.h();
                break;
        }
    }
}
