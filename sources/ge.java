// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ge extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je b;

    public /* synthetic */ ge(je jeVar, byte b) {
        this.a = b;
        this.b = jeVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        je jeVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = jeVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(jeVar);
                    break;
                }
                break;
            default:
                jeVar.u().removeView(jeVar.n1);
                DialogInterface.OnDismissListener onDismissListener = jeVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(jeVar);
                    break;
                }
                break;
        }
    }
}
