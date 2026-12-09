// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l1b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb8 b;
    public final /* synthetic */ h3b c;

    /* JADX WARN: Multi-variable type inference failed */
    public l1b(h3b h3bVar, int i, lb8 lb8Var) {
        this.c = h3bVar;
        this.a = i;
        this.b = lb8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h3b h3bVar = this.c;
        h3bVar.J1();
        r1b r1bVar = h3bVar.X1;
        byte b = this.a;
        r1bVar.setVisibility(b == 0 ? 0 : 8);
        h3bVar.j2.setVisibility(b == 1 ? 0 : 8);
        h3bVar.s2.setVisibility(b == 2 ? 0 : 8);
        h3bVar.u2.setVisibility(b == 3 ? 0 : 8);
        h3bVar.x2();
        h3bVar.U2 = null;
        lb8 lb8Var = this.b;
        if (lb8Var != null) {
            lb8Var.run();
        }
    }
}
