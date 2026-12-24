// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class job extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ znb b;

    public /* synthetic */ job(znb znbVar, byte b) {
        this.a = b;
        this.b = znbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        znb znbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                qob qobVar = znbVar.b;
                lp9 lp9Var = qobVar.u1;
                if (lp9Var != null) {
                    lp9Var.b();
                    qobVar.w.removeView(qobVar.u1);
                }
                qobVar.u1 = null;
                qobVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                lp9 lp9Var2 = znbVar.b.u1;
                if (lp9Var2 != null) {
                    lp9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
