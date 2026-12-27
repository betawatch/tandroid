// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ks5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os5 b;

    public /* synthetic */ ks5(os5 os5Var, byte b) {
        this.a = b;
        this.b = os5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        os5 os5Var = this.b;
        switch (b) {
            case 0:
                os5Var.d = null;
                lb5 lb5Var = new lb5(this, (byte) 20);
                os5Var.e = lb5Var;
                an.i3(lb5Var, os5Var.w);
                break;
            default:
                os5Var.setVisibility(4);
                os5Var.c = null;
                os5Var.d = null;
                break;
        }
    }
}
