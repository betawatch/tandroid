// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf b;

    public /* synthetic */ hf(lf lfVar, byte b) {
        this.a = b;
        this.b = lfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lf lfVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = lfVar.t1;
                if (onShowListener != null) {
                    onShowListener.onShow(lfVar);
                    break;
                }
                break;
            default:
                lfVar.u().removeView(lfVar.q1);
                DialogInterface.OnDismissListener onDismissListener = lfVar.u1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(lfVar);
                    break;
                }
                break;
        }
    }
}
