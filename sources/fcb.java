// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class fcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc8 b;
    public final /* synthetic */ geb c;

    /* JADX WARN: Multi-variable type inference failed */
    public fcb(geb gebVar, int i, vc8 vc8Var) {
        this.c = gebVar;
        this.a = i;
        this.b = vc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        geb gebVar = this.c;
        gebVar.O1();
        mcb mcbVar = gebVar.a2;
        byte b = this.a;
        mcbVar.setVisibility(b == 0 ? 0 : 8);
        gebVar.p2.setVisibility(b == 1 ? 0 : 8);
        gebVar.y2.setVisibility(b == 2 ? 0 : 8);
        gebVar.A2.setVisibility(b == 3 ? 0 : 8);
        gebVar.F2();
        gebVar.d3 = null;
        vc8 vc8Var = this.b;
        if (vc8Var != null) {
            vc8Var.run();
        }
    }
}
