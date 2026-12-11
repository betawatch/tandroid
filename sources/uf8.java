// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uf8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf8 b;

    public /* synthetic */ uf8(wf8 wf8Var, byte b) {
        this.a = b;
        this.b = wf8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wf8 wf8Var = this.b;
        switch (b) {
            case 0:
                wf8Var.s = null;
                break;
            default:
                wf8Var.w = null;
                break;
        }
    }
}
