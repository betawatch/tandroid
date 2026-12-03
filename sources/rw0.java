// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rw0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ rw0(ux0 ux0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ux0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = ux0Var.R;
                paint.setColor(lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ux0Var.F();
                ux0Var.f.invalidate();
                ow owVar = ux0Var.Z0;
                if (owVar != null) {
                    owVar.b(ol.B(paint.getColor()) <= 0.721f, false);
                    ux0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ux0Var.K();
                break;
            default:
                ux0Var.T = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ux0Var.i();
                break;
        }
    }
}
