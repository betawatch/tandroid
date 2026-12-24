// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class q4b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n68 b;
    public final /* synthetic */ o6b c;

    /* JADX WARN: Multi-variable type inference failed */
    public q4b(o6b o6bVar, int i, n68 n68Var) {
        this.c = o6bVar;
        this.a = i;
        this.b = n68Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o6b o6bVar = this.c;
        o6bVar.O1();
        x4b x4bVar = o6bVar.X1;
        byte b = this.a;
        x4bVar.setVisibility(b == 0 ? 0 : 8);
        o6bVar.m2.setVisibility(b == 1 ? 0 : 8);
        o6bVar.v2.setVisibility(b == 2 ? 0 : 8);
        o6bVar.x2.setVisibility(b == 3 ? 0 : 8);
        o6bVar.F2();
        o6bVar.a3 = null;
        n68 n68Var = this.b;
        if (n68Var != null) {
            n68Var.run();
        }
    }
}
