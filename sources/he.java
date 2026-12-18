// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class he extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ke b;

    public /* synthetic */ he(ke keVar, byte b) {
        this.a = b;
        this.b = keVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ke keVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = keVar.t1;
                if (onShowListener != null) {
                    onShowListener.onShow(keVar);
                    break;
                }
                break;
            default:
                keVar.u().removeView(keVar.q1);
                DialogInterface.OnDismissListener onDismissListener = keVar.u1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(keVar);
                    break;
                }
                break;
        }
    }
}
