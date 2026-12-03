// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sd extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vd b;

    public /* synthetic */ sd(vd vdVar, byte b) {
        this.a = b;
        this.b = vdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vd vdVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = vdVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(vdVar);
                    break;
                }
                break;
            default:
                vdVar.t().removeView(vdVar.n1);
                DialogInterface.OnDismissListener onDismissListener = vdVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(vdVar);
                    break;
                }
                break;
        }
    }
}
