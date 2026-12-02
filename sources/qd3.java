// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd3 b;

    public /* synthetic */ qd3(yd3 yd3Var, pd9 pd9Var, byte b) {
        this.a = b;
        this.b = yd3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yd3 yd3Var = this.b;
        switch (b) {
            case 0:
                yd3Var.Q();
                break;
            default:
                yd3Var.M();
                break;
        }
    }
}
