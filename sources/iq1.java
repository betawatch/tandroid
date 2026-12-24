// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class iq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ zv1 d;

    public iq1(zv1 zv1Var, boolean z, boolean z2, boolean z3) {
        this.d = zv1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        zv1 zv1Var = this.d;
        zv1Var.c3 = null;
        zv1Var.Z2.setVisibility(this.a ? 0 : 4);
        zv1Var.b3.setVisibility(this.b ? 0 : 4);
        zv1Var.a3.setVisibility(this.c ? 0 : 4);
    }
}
