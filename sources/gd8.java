// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gd8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd8 b;

    public /* synthetic */ gd8(hd8 hd8Var, byte b) {
        this.a = b;
        this.b = hd8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hd8 hd8Var = this.b;
        switch (b) {
            case 0:
                hd8Var.K = null;
                hd8Var.f.f(new p18(this, (byte) 11));
                break;
            default:
                hd8Var.f.f(new p18(this, (byte) 12));
                break;
        }
    }
}
