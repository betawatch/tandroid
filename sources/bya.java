// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
