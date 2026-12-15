// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jaa extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ iaa b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ iaa e;
    public final /* synthetic */ laa f;

    public jaa(laa laaVar, boolean z, iaa iaaVar, boolean[] zArr, boolean z2, iaa iaaVar2) {
        this.f = laaVar;
        this.a = z;
        this.b = iaaVar;
        this.c = zArr;
        this.d = z2;
        this.e = iaaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        iaa iaaVar;
        laa laaVar = this.f;
        v86 v86Var = laaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        laaVar.J = f;
        bm.Z1(laaVar.c, laaVar.d, f, laaVar.e);
        v86Var.invalidate();
        if (!z) {
            laaVar.w.setAlpha(laaVar.J);
        }
        if (laaVar.J < 0.5f && !z && (iaaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                iaaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                laaVar.a.b = false;
                laaVar.Q.i0.invalidate();
            }
            uv7.e().k(uv7.m1, 4);
        }
        laaVar.L = null;
        v86Var.invalidate();
        iaa iaaVar2 = this.e;
        if (iaaVar2 != null) {
            iaaVar2.run();
        }
    }
}
