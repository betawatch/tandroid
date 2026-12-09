// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class skb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ikb b;

    public /* synthetic */ skb(ikb ikbVar, byte b) {
        this.a = b;
        this.b = ikbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ikb ikbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zkb zkbVar = ikbVar.b;
                nm9 nm9Var = zkbVar.u1;
                if (nm9Var != null) {
                    nm9Var.b();
                    zkbVar.w.removeView(zkbVar.u1);
                }
                zkbVar.u1 = null;
                zkbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                nm9 nm9Var2 = ikbVar.b.u1;
                if (nm9Var2 != null) {
                    nm9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
