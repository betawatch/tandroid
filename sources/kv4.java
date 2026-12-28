// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kv4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv4 b;

    public /* synthetic */ kv4(lv4 lv4Var, byte b) {
        this.a = b;
        this.b = lv4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lv4 lv4Var = this.b;
        switch (b) {
            case 0:
                yv7.f(lv4Var.r.a).j(lv4Var.f);
                lv4Var.requestLayout();
                break;
            default:
                lv4Var.d = null;
                lv4Var.a = null;
                lv4Var.b = false;
                break;
        }
    }
}
