// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h0b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z98 b;
    public final /* synthetic */ d2b c;

    /* JADX WARN: Multi-variable type inference failed */
    public h0b(d2b d2bVar, int i, z98 z98Var) {
        this.c = d2bVar;
        this.a = i;
        this.b = z98Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d2b d2bVar = this.c;
        d2bVar.J1();
        n0b n0bVar = d2bVar.X1;
        byte b = this.a;
        n0bVar.setVisibility(b == 0 ? 0 : 8);
        d2bVar.j2.setVisibility(b == 1 ? 0 : 8);
        d2bVar.s2.setVisibility(b == 2 ? 0 : 8);
        d2bVar.u2.setVisibility(b == 3 ? 0 : 8);
        d2bVar.w2();
        d2bVar.T2 = null;
        z98 z98Var = this.b;
        if (z98Var != null) {
            z98Var.run();
        }
    }
}
