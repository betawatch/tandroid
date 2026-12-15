// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class le5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg5 b;
    public final /* synthetic */ sf5 c;

    public /* synthetic */ le5(sf5 sf5Var, tg5 tg5Var, byte b) {
        this.a = b;
        this.c = sf5Var;
        this.b = tg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sf5 sf5Var = this.c;
        tg5 tg5Var = this.b;
        switch (b) {
            case 0:
                if (tg5Var.getParent() != null) {
                    sf5Var.b.removeView(tg5Var);
                    break;
                }
                break;
            default:
                if (tg5Var.getParent() != null) {
                    sf5Var.b.removeView(tg5Var);
                    break;
                }
                break;
        }
    }
}
