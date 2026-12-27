// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class br3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp9 b;
    public final /* synthetic */ vl3 c;
    public final /* synthetic */ yn3 d;

    public /* synthetic */ br3(yn3 yn3Var, pp9 pp9Var, vl3 vl3Var, byte b) {
        this.a = b;
        this.d = yn3Var;
        this.b = pp9Var;
        this.c = vl3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pp9 pp9Var = this.b;
        yn3 yn3Var = this.d;
        vl3 vl3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                vl3Var.setClipProgress(0.0f);
                vl3Var.setElevation(0.0f);
                yn3Var.d(pp9Var);
                yn3Var.x.remove(pp9Var);
                yn3Var.A();
                break;
            default:
                animator.removeAllListeners();
                vl3Var.setClipProgress(0.0f);
                vl3Var.setElevation(0.0f);
                yn3Var.d(pp9Var);
                yn3Var.x.remove(pp9Var);
                yn3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        yn3 yn3Var = this.d;
        switch (b) {
            case 0:
                yn3Var.y();
                break;
            default:
                yn3Var.y();
                break;
        }
    }
}
