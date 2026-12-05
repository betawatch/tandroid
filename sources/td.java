// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class td extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd b;

    public /* synthetic */ td(wd wdVar, byte b) {
        this.a = b;
        this.b = wdVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wd wdVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = wdVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(wdVar);
                    break;
                }
                break;
            default:
                wdVar.t().removeView(wdVar.n1);
                DialogInterface.OnDismissListener onDismissListener = wdVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(wdVar);
                    break;
                }
                break;
        }
    }
}
