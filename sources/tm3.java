// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd9 b;
    public final /* synthetic */ mh3 c;
    public final /* synthetic */ qj3 d;

    public /* synthetic */ tm3(qj3 qj3Var, pd9 pd9Var, mh3 mh3Var, byte b) {
        this.a = b;
        this.d = qj3Var;
        this.b = pd9Var;
        this.c = mh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pd9 pd9Var = this.b;
        qj3 qj3Var = this.d;
        mh3 mh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                mh3Var.setClipProgress(0.0f);
                mh3Var.setElevation(0.0f);
                qj3Var.d(pd9Var);
                qj3Var.x.remove(pd9Var);
                qj3Var.A();
                break;
            default:
                animator.removeAllListeners();
                mh3Var.setClipProgress(0.0f);
                mh3Var.setElevation(0.0f);
                qj3Var.d(pd9Var);
                qj3Var.x.remove(pd9Var);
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
