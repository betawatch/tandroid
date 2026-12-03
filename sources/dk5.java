// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk5 b;

    public /* synthetic */ dk5(hk5 hk5Var, byte b) {
        this.a = b;
        this.b = hk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hk5 hk5Var = this.b;
        switch (b) {
            case 0:
                hk5Var.d = null;
                sc5 sc5Var = new sc5(this, (byte) 10);
                hk5Var.e = sc5Var;
                pl.f3(sc5Var, hk5Var.w);
                break;
            default:
                hk5Var.setVisibility(4);
                hk5Var.c = null;
                hk5Var.d = null;
                break;
        }
    }
}
