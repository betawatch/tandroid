// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ap4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp4 b;

    public /* synthetic */ ap4(gp4 gp4Var, byte b) {
        this.a = b;
        this.b = gp4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gp4 gp4Var = this.b;
        switch (b) {
            case 0:
                gp4Var.a.c(false, true);
                break;
            default:
                gp4Var.y = null;
                break;
        }
    }
}
