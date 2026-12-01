// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pi4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ m42 b;

    public pi4(m42 m42Var) {
        this.b = m42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m42 m42Var = this.b;
        switch (b) {
            case 0:
                ((aj4) m42Var.d).m0.e();
                break;
            default:
                sm4 sm4Var = m42Var.b;
                sm4Var.setAlpha(1.0f);
                jc9.w0(sm4Var);
                ((aj4) m42Var.d).b.removeView(sm4Var);
                break;
        }
    }

    public pi4(m42 m42Var, jc9 jc9Var) {
        this.b = m42Var;
    }
}
