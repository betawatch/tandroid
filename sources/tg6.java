// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tg6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug6 b;
    public final /* synthetic */ vg6 c;

    public /* synthetic */ tg6(vg6 vg6Var, ug6 ug6Var, byte b) {
        this.a = b;
        this.c = vg6Var;
        this.b = ug6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vg6 vg6Var = this.c;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.f = null;
                vg6Var.a();
                break;
            default:
                ug6Var.f = null;
                vg6Var.a();
                break;
        }
    }
}
