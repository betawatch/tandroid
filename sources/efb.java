// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class efb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ueb b;

    public /* synthetic */ efb(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                lfb lfbVar = uebVar.b;
                d9b d9bVar = lfbVar.u1;
                if (d9bVar != null) {
                    d9bVar.b();
                    lfbVar.w.removeView(lfbVar.u1);
                }
                lfbVar.u1 = null;
                lfbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                d9b d9bVar2 = uebVar.b.u1;
                if (d9bVar2 != null) {
                    d9bVar2.a(true);
                    break;
                }
                break;
        }
    }
}
