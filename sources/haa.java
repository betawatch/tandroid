// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class haa extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ gaa b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ gaa e;
    public final /* synthetic */ jaa f;

    public haa(jaa jaaVar, boolean z, gaa gaaVar, boolean[] zArr, boolean z2, gaa gaaVar2) {
        this.f = jaaVar;
        this.a = z;
        this.b = gaaVar;
        this.c = zArr;
        this.d = z2;
        this.e = gaaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        gaa gaaVar;
        jaa jaaVar = this.f;
        t86 t86Var = jaaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        jaaVar.J = f;
        bm.Z1(jaaVar.c, jaaVar.d, f, jaaVar.e);
        t86Var.invalidate();
        if (!z) {
            jaaVar.w.setAlpha(jaaVar.J);
        }
        if (jaaVar.J < 0.5f && !z && (gaaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                gaaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                jaaVar.a.b = false;
                jaaVar.Q.i0.invalidate();
            }
            sv7.e().k(sv7.m1, 4);
        }
        jaaVar.L = null;
        t86Var.invalidate();
        gaa gaaVar2 = this.e;
        if (gaaVar2 != null) {
            gaaVar2.run();
        }
    }
}
