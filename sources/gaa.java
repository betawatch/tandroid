// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gaa extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ faa b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ faa e;
    public final /* synthetic */ iaa f;

    public gaa(iaa iaaVar, boolean z, faa faaVar, boolean[] zArr, boolean z2, faa faaVar2) {
        this.f = iaaVar;
        this.a = z;
        this.b = faaVar;
        this.c = zArr;
        this.d = z2;
        this.e = faaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        faa faaVar;
        iaa iaaVar = this.f;
        s86 s86Var = iaaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        iaaVar.J = f;
        bm.Z1(iaaVar.c, iaaVar.d, f, iaaVar.e);
        s86Var.invalidate();
        if (!z) {
            iaaVar.w.setAlpha(iaaVar.J);
        }
        if (iaaVar.J < 0.5f && !z && (faaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                faaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                iaaVar.a.b = false;
                iaaVar.Q.i0.invalidate();
            }
            rv7.e().k(rv7.m1, 4);
        }
        iaaVar.L = null;
        s86Var.invalidate();
        faa faaVar2 = this.e;
        if (faaVar2 != null) {
            faaVar2.run();
        }
    }
}
