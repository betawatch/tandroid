// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ef extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf b;

    public /* synthetic */ ef(hf hfVar, byte b) {
        this.a = b;
        this.b = hfVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hf hfVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = hfVar.t1;
                if (onShowListener != null) {
                    onShowListener.onShow(hfVar);
                    break;
                }
                break;
            default:
                hfVar.u().removeView(hfVar.q1);
                DialogInterface.OnDismissListener onDismissListener = hfVar.u1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(hfVar);
                    break;
                }
                break;
        }
    }
}
