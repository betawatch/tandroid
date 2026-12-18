// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mr5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qr5 b;

    public /* synthetic */ mr5(qr5 qr5Var, byte b) {
        this.a = b;
        this.b = qr5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qr5 qr5Var = this.b;
        switch (b) {
            case 0:
                qr5Var.d = null;
                ff5 ff5Var = new ff5(this, (byte) 14);
                qr5Var.e = ff5Var;
                cm.g3(ff5Var, qr5Var.w);
                break;
            default:
                qr5Var.setVisibility(4);
                qr5Var.c = null;
                qr5Var.d = null;
                break;
        }
    }
}
