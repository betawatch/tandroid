// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class uya extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r88 b;
    public final /* synthetic */ q0b c;

    /* JADX WARN: Multi-variable type inference failed */
    public uya(q0b q0bVar, int i, r88 r88Var) {
        this.c = q0bVar;
        this.a = i;
        this.b = r88Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        q0b q0bVar = this.c;
        q0bVar.J1();
        aza azaVar = q0bVar.X1;
        byte b = this.a;
        azaVar.setVisibility(b == 0 ? 0 : 8);
        q0bVar.j2.setVisibility(b == 1 ? 0 : 8);
        q0bVar.s2.setVisibility(b == 2 ? 0 : 8);
        q0bVar.u2.setVisibility(b == 3 ? 0 : 8);
        q0bVar.w2();
        q0bVar.T2 = null;
        r88 r88Var = this.b;
        if (r88Var != null) {
            r88Var.run();
        }
    }
}
