// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ee5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ge5 b;

    public /* synthetic */ ee5(ge5 ge5Var, byte b) {
        this.a = b;
        this.b = ge5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ge5 ge5Var = this.b;
        switch (b) {
            case 0:
                ge5Var.F = false;
                ge5Var.invalidate();
                break;
            case 1:
                fe5 fe5Var = ge5Var.b0;
                float f = ge5Var.W ? 0.0f : 1.0f;
                ge5Var.a0 = f;
                fe5Var.setAlpha(f);
                fe5Var.setVisibility(ge5Var.W ? 8 : 0);
                ge5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                ge5Var.H0 = null;
                ce5 ce5Var = ge5Var.a;
                ce5Var.setRotationY(0.0f);
                if (!ge5Var.I0) {
                    ce5Var.d.a();
                    break;
                }
                break;
            case 3:
                ge5Var.F = false;
                break;
            default:
                ge5Var.F = false;
                break;
        }
    }
}
