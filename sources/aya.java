// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class aya extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a88 b;
    public final /* synthetic */ wza c;

    /* JADX WARN: Multi-variable type inference failed */
    public aya(wza wzaVar, int i, a88 a88Var) {
        this.c = wzaVar;
        this.a = i;
        this.b = a88Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wza wzaVar = this.c;
        wzaVar.J1();
        gya gyaVar = wzaVar.X1;
        byte b = this.a;
        gyaVar.setVisibility(b == 0 ? 0 : 8);
        wzaVar.j2.setVisibility(b == 1 ? 0 : 8);
        wzaVar.s2.setVisibility(b == 2 ? 0 : 8);
        wzaVar.u2.setVisibility(b == 3 ? 0 : 8);
        wzaVar.w2();
        wzaVar.T2 = null;
        a88 a88Var = this.b;
        if (a88Var != null) {
            a88Var.run();
        }
    }
}
