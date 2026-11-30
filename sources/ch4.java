// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ch4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih4 b;

    public /* synthetic */ ch4(ih4 ih4Var, byte b) {
        this.a = b;
        this.b = ih4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ih4 ih4Var = this.b;
        switch (b) {
            case 0:
                if (ih4Var.D0 == animator) {
                    ih4Var.D0 = null;
                    break;
                }
                break;
            default:
                ih4Var.W = ih4Var.e0;
                ih4Var.d0 = ih4Var.h0;
                ih4Var.a0 = ih4Var.f0;
                ih4Var.b0 = ih4Var.g0;
                ih4Var.e0 = -1;
                ih4Var.f0 = -1;
                ih4Var.g0 = -1;
                ih4Var.h0 = -1;
                break;
        }
    }
}
