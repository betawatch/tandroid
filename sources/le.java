// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class le extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oe b;

    public /* synthetic */ le(oe oeVar, byte b) {
        this.a = b;
        this.b = oeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oe oeVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = oeVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(oeVar);
                    break;
                }
                break;
            default:
                oeVar.t().removeView(oeVar.n1);
                DialogInterface.OnDismissListener onDismissListener = oeVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(oeVar);
                    break;
                }
                break;
        }
    }
}
