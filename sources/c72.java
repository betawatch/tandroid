// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ d72 b;

    public c72(d72 d72Var) {
        this.b = d72Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d72 d72Var = this.b;
        switch (b) {
            case 0:
                ((f72) d72Var.d).Y.e();
                break;
            default:
                pt4 pt4Var = d72Var.b;
                pt4Var.setAlpha(1.0f);
                gp9.w0(pt4Var);
                ((f72) d72Var.d).b0.N.removeView(pt4Var);
                break;
        }
    }

    public c72(d72 d72Var, gp9 gp9Var) {
        this.b = d72Var;
    }
}
