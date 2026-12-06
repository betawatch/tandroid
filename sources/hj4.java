// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj4 b;

    public /* synthetic */ hj4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                if (nj4Var.D0 == animator) {
                    nj4Var.D0 = null;
                    break;
                }
                break;
            default:
                nj4Var.W = nj4Var.e0;
                nj4Var.d0 = nj4Var.h0;
                nj4Var.a0 = nj4Var.f0;
                nj4Var.b0 = nj4Var.g0;
                nj4Var.e0 = -1;
                nj4Var.f0 = -1;
                nj4Var.g0 = -1;
                nj4Var.h0 = -1;
                break;
        }
    }
}
