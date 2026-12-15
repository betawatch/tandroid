// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ gw1 d;

    public kq1(gw1 gw1Var, boolean z, boolean z2, boolean z3) {
        this.d = gw1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        gw1 gw1Var = this.d;
        gw1Var.b3 = null;
        gw1Var.Y2.setVisibility(this.a ? 0 : 4);
        gw1Var.a3.setVisibility(this.b ? 0 : 4);
        gw1Var.Z2.setVisibility(this.c ? 0 : 4);
    }
}
