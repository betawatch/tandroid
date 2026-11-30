// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g95 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha5 b;

    public /* synthetic */ g95(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ha5 ha5Var = this.b;
        switch (b) {
            case 0:
                ha5Var.O1.setVisibility(4);
                ha5Var.P1.setVisibility(4);
                ha5Var.N1.setVisibility(4);
                break;
            default:
                ha5Var.a2 = null;
                break;
        }
    }
}
