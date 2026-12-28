// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d1b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc8 b;
    public final /* synthetic */ c3b c;

    /* JADX WARN: Multi-variable type inference failed */
    public d1b(c3b c3bVar, int i, dc8 dc8Var) {
        this.c = c3bVar;
        this.a = i;
        this.b = dc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        c3b c3bVar = this.c;
        c3bVar.O1();
        l1b l1bVar = c3bVar.a2;
        byte b = this.a;
        l1bVar.setVisibility(b == 0 ? 0 : 8);
        c3bVar.p2.setVisibility(b == 1 ? 0 : 8);
        c3bVar.y2.setVisibility(b == 2 ? 0 : 8);
        c3bVar.A2.setVisibility(b == 3 ? 0 : 8);
        c3bVar.F2();
        c3bVar.d3 = null;
        dc8 dc8Var = this.b;
        if (dc8Var != null) {
            dc8Var.run();
        }
    }
}
