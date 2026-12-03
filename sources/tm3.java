// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ od9 b;
    public final /* synthetic */ mh3 c;
    public final /* synthetic */ qj3 d;

    public /* synthetic */ tm3(qj3 qj3Var, od9 od9Var, mh3 mh3Var, byte b) {
        this.a = b;
        this.d = qj3Var;
        this.b = od9Var;
        this.c = mh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        od9 od9Var = this.b;
        qj3 qj3Var = this.d;
        mh3 mh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                mh3Var.setClipProgress(0.0f);
                mh3Var.setElevation(0.0f);
                qj3Var.d(od9Var);
                qj3Var.x.remove(od9Var);
                qj3Var.A();
                break;
            default:
                animator.removeAllListeners();
                mh3Var.setClipProgress(0.0f);
                mh3Var.setElevation(0.0f);
                qj3Var.d(od9Var);
                qj3Var.x.remove(od9Var);
                qj3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        qj3 qj3Var = this.d;
        switch (b) {
            case 0:
                qj3Var.y();
                break;
            default:
                qj3Var.y();
                break;
        }
    }
}
