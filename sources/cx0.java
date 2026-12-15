// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cx0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ cx0(fy0 fy0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = fy0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = fy0Var.R;
                paint.setColor(hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                fy0Var.F();
                fy0Var.f.invalidate();
                zw zwVar = fy0Var.Z0;
                if (zwVar != null) {
                    zwVar.b(bm.B(paint.getColor()) <= 0.721f, false);
                    fy0Var.Z0.setBackgroundColor(paint.getColor());
                }
                fy0Var.K();
                break;
            default:
                fy0Var.T = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                fy0Var.h();
                break;
        }
    }
}
