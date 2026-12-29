// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff b;

    public /* synthetic */ cf(ff ffVar, byte b) {
        this.a = b;
        this.b = ffVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ff ffVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = ffVar.t1;
                if (onShowListener != null) {
                    onShowListener.onShow(ffVar);
                    break;
                }
                break;
            default:
                ffVar.u().removeView(ffVar.q1);
                DialogInterface.OnDismissListener onDismissListener = ffVar.u1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ffVar);
                    break;
                }
                break;
        }
    }
}
