// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qx0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ qx0(ty0 ty0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ty0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = ty0Var.U;
                paint.setColor(lq2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ty0Var.F();
                ty0Var.f.invalidate();
                bx bxVar = ty0Var.c1;
                if (bxVar != null) {
                    bxVar.b(cm.B(paint.getColor()) <= 0.721f, false);
                    ty0Var.c1.setBackgroundColor(paint.getColor());
                }
                ty0Var.K();
                break;
            default:
                ty0Var.W = lq2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ty0Var.h();
                break;
        }
    }
}
