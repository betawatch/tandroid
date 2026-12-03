// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ck5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk5 b;

    public /* synthetic */ ck5(gk5 gk5Var, byte b) {
        this.a = b;
        this.b = gk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gk5 gk5Var = this.b;
        switch (b) {
            case 0:
                gk5Var.d = null;
                rc5 rc5Var = new rc5(this, (byte) 10);
                gk5Var.e = rc5Var;
                ol.e3(rc5Var, gk5Var.w);
                break;
            default:
                gk5Var.setVisibility(4);
                gk5Var.c = null;
                gk5Var.d = null;
                break;
        }
    }
}
