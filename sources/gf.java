// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf b;

    public /* synthetic */ gf(kf kfVar, byte b) {
        this.a = b;
        this.b = kfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kf kfVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = kfVar.t1;
                if (onShowListener != null) {
                    onShowListener.onShow(kfVar);
                    break;
                }
                break;
            default:
                kfVar.u().removeView(kfVar.q1);
                DialogInterface.OnDismissListener onDismissListener = kfVar.u1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(kfVar);
                    break;
                }
                break;
        }
    }
}
