// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cb2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db2 b;

    public /* synthetic */ cb2(db2 db2Var, byte b) {
        this.a = b;
        this.b = db2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.U = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        db2 db2Var = this.b;
        switch (b) {
            case 0:
                if (db2Var.U == animator) {
                    db2Var.getSubtitleTextView().setVisibility(4);
                    db2Var.U = null;
                    break;
                }
                break;
            default:
                db2Var.U = null;
                break;
        }
    }
}
