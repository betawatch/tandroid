// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class daa extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ caa b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ caa e;
    public final /* synthetic */ faa f;

    public daa(faa faaVar, boolean z, caa caaVar, boolean[] zArr, boolean z2, caa caaVar2) {
        this.f = faaVar;
        this.a = z;
        this.b = caaVar;
        this.c = zArr;
        this.d = z2;
        this.e = caaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        caa caaVar;
        faa faaVar = this.f;
        q86 q86Var = faaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        faaVar.J = f;
        bm.Z1(faaVar.c, faaVar.d, f, faaVar.e);
        q86Var.invalidate();
        if (!z) {
            faaVar.w.setAlpha(faaVar.J);
        }
        if (faaVar.J < 0.5f && !z && (caaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                caaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                faaVar.a.b = false;
                faaVar.Q.i0.invalidate();
            }
            ov7.e().k(ov7.m1, 4);
        }
        faaVar.L = null;
        q86Var.invalidate();
        caa caaVar2 = this.e;
        if (caaVar2 != null) {
            caaVar2.run();
        }
    }
}
