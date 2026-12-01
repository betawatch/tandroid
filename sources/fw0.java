// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fw0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ fw0(ix0 ix0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ix0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = ix0Var.R;
                paint.setColor(yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ix0Var.F();
                ix0Var.f.invalidate();
                bw bwVar = ix0Var.Z0;
                if (bwVar != null) {
                    bwVar.b(gl.B(paint.getColor()) <= 0.721f, false);
                    ix0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ix0Var.K();
                break;
            default:
                ix0Var.T = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ix0Var.i();
                break;
        }
    }
}
