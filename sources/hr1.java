// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hr1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ zw1 d;

    public hr1(zw1 zw1Var, boolean z, boolean z2, boolean z3) {
        this.d = zw1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        zw1 zw1Var = this.d;
        zw1Var.e3 = null;
        zw1Var.b3.setVisibility(this.a ? 0 : 4);
        zw1Var.d3.setVisibility(this.b ? 0 : 4);
        zw1Var.c3.setVisibility(this.c ? 0 : 4);
    }
}
