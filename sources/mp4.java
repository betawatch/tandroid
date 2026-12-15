// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class mp4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp4 b;

    public /* synthetic */ mp4(rp4 rp4Var, byte b) {
        this.a = b;
        this.b = rp4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rp4 rp4Var = this.b;
        switch (b) {
            case 0:
                rp4Var.a.c(false, true);
                break;
            default:
                rp4Var.y = null;
                break;
        }
    }
}
