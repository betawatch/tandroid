// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ld extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ od b;

    public /* synthetic */ ld(od odVar, byte b) {
        this.a = b;
        this.b = odVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        od odVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = odVar.q1;
                if (onShowListener != null) {
                    onShowListener.onShow(odVar);
                    break;
                }
                break;
            default:
                odVar.t().removeView(odVar.n1);
                DialogInterface.OnDismissListener onDismissListener = odVar.r1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(odVar);
                    break;
                }
                break;
        }
    }
}
