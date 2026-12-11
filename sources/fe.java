// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fe extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie b;

    public /* synthetic */ fe(ie ieVar, byte b) {
        this.a = b;
        this.b = ieVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ie ieVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = ieVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(ieVar);
                    break;
                }
                break;
            default:
                ieVar.u().removeView(ieVar.n1);
                DialogInterface.OnDismissListener onDismissListener = ieVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ieVar);
                    break;
                }
                break;
        }
    }
}
