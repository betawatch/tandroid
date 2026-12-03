// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lt4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt4 b;

    public /* synthetic */ lt4(mt4 mt4Var, byte b) {
        this.a = b;
        this.b = mt4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mt4 mt4Var = this.b;
        switch (b) {
            case 0:
                es7.f(mt4Var.r.a).j(mt4Var.f);
                mt4Var.requestLayout();
                break;
            default:
                mt4Var.d = null;
                mt4Var.a = null;
                mt4Var.b = false;
                break;
        }
    }
}
