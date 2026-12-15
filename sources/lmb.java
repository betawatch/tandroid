// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lmb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bmb b;

    public /* synthetic */ lmb(bmb bmbVar, byte b) {
        this.a = b;
        this.b = bmbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bmb bmbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                smb smbVar = bmbVar.b;
                pn9 pn9Var = smbVar.u1;
                if (pn9Var != null) {
                    pn9Var.b();
                    smbVar.w.removeView(smbVar.u1);
                }
                smbVar.u1 = null;
                smbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                pn9 pn9Var2 = bmbVar.b.u1;
                if (pn9Var2 != null) {
                    pn9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
