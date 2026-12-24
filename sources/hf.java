// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
