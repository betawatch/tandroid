// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu4 b;

    public /* synthetic */ bu4(cu4 cu4Var, byte b) {
        this.a = b;
        this.b = cu4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cu4 cu4Var = this.b;
        switch (b) {
            case 0:
                ru7.f(cu4Var.r.a).j(cu4Var.f);
                cu4Var.requestLayout();
                break;
            default:
                cu4Var.d = null;
                cu4Var.a = null;
                cu4Var.b = false;
                break;
        }
    }
}
