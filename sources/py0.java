// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class py0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ py0(sz0 sz0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = sz0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = sz0Var.U;
                paint.setColor(or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                sz0Var.F();
                sz0Var.f.invalidate();
                cy cyVar = sz0Var.c1;
                if (cyVar != null) {
                    cyVar.b(cn.B(paint.getColor()) <= 0.721f, false);
                    sz0Var.c1.setBackgroundColor(paint.getColor());
                }
                sz0Var.K();
                break;
            default:
                sz0Var.W = or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                sz0Var.h();
                break;
        }
    }
}
