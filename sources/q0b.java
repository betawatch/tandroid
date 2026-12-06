// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q0b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ga8 b;
    public final /* synthetic */ m2b c;

    /* JADX WARN: Multi-variable type inference failed */
    public q0b(m2b m2bVar, int i, ga8 ga8Var) {
        this.c = m2bVar;
        this.a = i;
        this.b = ga8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m2b m2bVar = this.c;
        m2bVar.J1();
        w0b w0bVar = m2bVar.X1;
        byte b = this.a;
        w0bVar.setVisibility(b == 0 ? 0 : 8);
        m2bVar.j2.setVisibility(b == 1 ? 0 : 8);
        m2bVar.s2.setVisibility(b == 2 ? 0 : 8);
        m2bVar.u2.setVisibility(b == 3 ? 0 : 8);
        m2bVar.w2();
        m2bVar.T2 = null;
        ga8 ga8Var = this.b;
        if (ga8Var != null) {
            ga8Var.run();
        }
    }
}
