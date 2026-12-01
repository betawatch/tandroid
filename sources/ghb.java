// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ghb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wgb b;

    public /* synthetic */ ghb(wgb wgbVar, byte b) {
        this.a = b;
        this.b = wgbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wgb wgbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nhb nhbVar = wgbVar.b;
                mj9 mj9Var = nhbVar.u1;
                if (mj9Var != null) {
                    mj9Var.b();
                    nhbVar.w.removeView(nhbVar.u1);
                }
                nhbVar.u1 = null;
                nhbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                mj9 mj9Var2 = wgbVar.b.u1;
                if (mj9Var2 != null) {
                    mj9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
