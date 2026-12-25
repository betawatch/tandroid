// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ps5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ts5 b;

    public /* synthetic */ ps5(ts5 ts5Var, byte b) {
        this.a = b;
        this.b = ts5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ts5 ts5Var = this.b;
        switch (b) {
            case 0:
                ts5Var.d = null;
                w85 w85Var = new w85(this, (byte) 22);
                ts5Var.e = w85Var;
                cn.h3(w85Var, ts5Var.w);
                break;
            default:
                ts5Var.setVisibility(4);
                ts5Var.c = null;
                ts5Var.d = null;
                break;
        }
    }
}
