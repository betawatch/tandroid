// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kja extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ jja b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ jja e;
    public final /* synthetic */ lja f;

    public kja(lja ljaVar, boolean z, jja jjaVar, boolean[] zArr, boolean z2, jja jjaVar2) {
        this.f = ljaVar;
        this.a = z;
        this.b = jjaVar;
        this.c = zArr;
        this.d = z2;
        this.e = jjaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        jja jjaVar;
        lja ljaVar = this.f;
        af6 af6Var = ljaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        ljaVar.M = f;
        an.a2(ljaVar.c, ljaVar.d, f, ljaVar.e);
        af6Var.invalidate();
        if (!z) {
            ljaVar.w.setAlpha(ljaVar.M);
        }
        if (ljaVar.M < 0.5f && !z && (jjaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                jjaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                ljaVar.a.b = false;
                ljaVar.T.l0.invalidate();
            }
            e38.e().k(e38.m1, 4);
        }
        ljaVar.O = null;
        af6Var.invalidate();
        jja jjaVar2 = this.e;
        if (jjaVar2 != null) {
            jjaVar2.run();
        }
    }
}
