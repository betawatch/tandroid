// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class dh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh3 b;

    public /* synthetic */ dh3(lh3 lh3Var, pp9 pp9Var, byte b) {
        this.a = b;
        this.b = lh3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lh3 lh3Var = this.b;
        switch (b) {
            case 0:
                lh3Var.Q();
                break;
            default:
                lh3Var.M();
                break;
        }
    }
}
