// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
