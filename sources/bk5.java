// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk5 b;

    public /* synthetic */ bk5(fk5 fk5Var, byte b) {
        this.a = b;
        this.b = fk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fk5 fk5Var = this.b;
        switch (b) {
            case 0:
                fk5Var.d = null;
                qc5 qc5Var = new qc5(this, (byte) 10);
                fk5Var.e = qc5Var;
                ol.e3(qc5Var, fk5Var.w);
                break;
            default:
                fk5Var.setVisibility(4);
                fk5Var.c = null;
                fk5Var.d = null;
                break;
        }
    }
}
