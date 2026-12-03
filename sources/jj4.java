// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ a52 b;

    public jj4(a52 a52Var) {
        this.b = a52Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                ((uj4) a52Var.d).m0.e();
                break;
            default:
                mn4 mn4Var = a52Var.b;
                mn4Var.setAlpha(1.0f);
                ad9.w0(mn4Var);
                ((uj4) a52Var.d).b.removeView(mn4Var);
                break;
        }
    }

    public jj4(a52 a52Var, ad9 ad9Var) {
        this.b = a52Var;
    }
}
