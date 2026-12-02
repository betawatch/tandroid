// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
