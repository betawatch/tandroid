// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bya extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b88 b;
    public final /* synthetic */ xza c;

    /* JADX WARN: Multi-variable type inference failed */
    public bya(xza xzaVar, int i, b88 b88Var) {
        this.c = xzaVar;
        this.a = i;
        this.b = b88Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        xza xzaVar = this.c;
        xzaVar.J1();
        hya hyaVar = xzaVar.X1;
        byte b = this.a;
        hyaVar.setVisibility(b == 0 ? 0 : 8);
        xzaVar.j2.setVisibility(b == 1 ? 0 : 8);
        xzaVar.s2.setVisibility(b == 2 ? 0 : 8);
        xzaVar.u2.setVisibility(b == 3 ? 0 : 8);
        xzaVar.w2();
        xzaVar.T2 = null;
        b88 b88Var = this.b;
        if (b88Var != null) {
            b88Var.run();
        }
    }
}
