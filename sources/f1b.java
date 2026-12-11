// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f1b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb8 b;
    public final /* synthetic */ d3b c;

    /* JADX WARN: Multi-variable type inference failed */
    public f1b(d3b d3bVar, int i, cb8 cb8Var) {
        this.c = d3bVar;
        this.a = i;
        this.b = cb8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d3b d3bVar = this.c;
        d3bVar.L1();
        m1b m1bVar = d3bVar.X1;
        byte b = this.a;
        m1bVar.setVisibility(b == 0 ? 0 : 8);
        d3bVar.m2.setVisibility(b == 1 ? 0 : 8);
        d3bVar.v2.setVisibility(b == 2 ? 0 : 8);
        d3bVar.x2.setVisibility(b == 3 ? 0 : 8);
        d3bVar.z2();
        d3bVar.X2 = null;
        cb8 cb8Var = this.b;
        if (cb8Var != null) {
            cb8Var.run();
        }
    }
}
