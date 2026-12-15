// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt7 b;

    public /* synthetic */ rs7(pt7 pt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pt7Var.f2();
                break;
            default:
                pt7Var.q1();
                break;
        }
    }
}
