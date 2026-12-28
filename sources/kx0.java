// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kx0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ kx0(ny0 ny0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ny0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = ny0Var.U;
                paint.setColor(ro2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ny0Var.F();
                ny0Var.f.invalidate();
                lx lxVar = ny0Var.c1;
                if (lxVar != null) {
                    lxVar.b(nm.B(paint.getColor()) <= 0.721f, false);
                    ny0Var.c1.setBackgroundColor(paint.getColor());
                }
                ny0Var.K();
                break;
            default:
                ny0Var.W = ro2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ny0Var.h();
                break;
        }
    }
}
