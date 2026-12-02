// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qp1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ov1 d;

    public qp1(ov1 ov1Var, boolean z, boolean z2, boolean z3) {
        this.d = ov1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ov1 ov1Var = this.d;
        ov1Var.b3 = null;
        ov1Var.Y2.setVisibility(this.a ? 0 : 4);
        ov1Var.a3.setVisibility(this.b ? 0 : 4);
        ov1Var.Z2.setVisibility(this.c ? 0 : 4);
    }
}
