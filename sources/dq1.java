// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ bw1 d;

    public dq1(bw1 bw1Var, boolean z, boolean z2, boolean z3) {
        this.d = bw1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bw1 bw1Var = this.d;
        bw1Var.b3 = null;
        bw1Var.Y2.setVisibility(this.a ? 0 : 4);
        bw1Var.a3.setVisibility(this.b ? 0 : 4);
        bw1Var.Z2.setVisibility(this.c ? 0 : 4);
    }
}
