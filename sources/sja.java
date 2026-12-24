// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sja extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ rja b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ rja e;
    public final /* synthetic */ tja f;

    public sja(tja tjaVar, boolean z, rja rjaVar, boolean[] zArr, boolean z2, rja rjaVar2) {
        this.f = tjaVar;
        this.a = z;
        this.b = rjaVar;
        this.c = zArr;
        this.d = z2;
        this.e = rjaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        rja rjaVar;
        tja tjaVar = this.f;
        if6 if6Var = tjaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        tjaVar.M = f;
        cn.a2(tjaVar.c, tjaVar.d, f, tjaVar.e);
        if6Var.invalidate();
        if (!z) {
            tjaVar.w.setAlpha(tjaVar.M);
        }
        if (tjaVar.M < 0.5f && !z && (rjaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                rjaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                tjaVar.a.b = false;
                tjaVar.T.l0.invalidate();
            }
            j38.e().k(j38.m1, 4);
        }
        tjaVar.O = null;
        if6Var.invalidate();
        rja rjaVar2 = this.e;
        if (rjaVar2 != null) {
            rjaVar2.run();
        }
    }
}
