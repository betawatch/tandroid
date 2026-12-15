// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s2b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc8 b;
    public final /* synthetic */ s4b c;

    /* JADX WARN: Multi-variable type inference failed */
    public s2b(s4b s4bVar, int i, hc8 hc8Var) {
        this.c = s4bVar;
        this.a = i;
        this.b = hc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        s4b s4bVar = this.c;
        s4bVar.L1();
        a3b a3bVar = s4bVar.X1;
        byte b = this.a;
        a3bVar.setVisibility(b == 0 ? 0 : 8);
        s4bVar.m2.setVisibility(b == 1 ? 0 : 8);
        s4bVar.v2.setVisibility(b == 2 ? 0 : 8);
        s4bVar.x2.setVisibility(b == 3 ? 0 : 8);
        s4bVar.y2();
        s4bVar.X2 = null;
        hc8 hc8Var = this.b;
        if (hc8Var != null) {
            hc8Var.run();
        }
    }
}
