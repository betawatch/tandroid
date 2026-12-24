// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class eca extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ dca b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ dca e;
    public final /* synthetic */ fca f;

    public eca(fca fcaVar, boolean z, dca dcaVar, boolean[] zArr, boolean z2, dca dcaVar2) {
        this.f = fcaVar;
        this.a = z;
        this.b = dcaVar;
        this.c = zArr;
        this.d = z2;
        this.e = dcaVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        dca dcaVar;
        fca fcaVar = this.f;
        bm6 bm6Var = fcaVar.s;
        boolean z = this.a;
        float f = z ? 1.0f : 0.0f;
        fcaVar.J = f;
        bm.a2(fcaVar.c, fcaVar.d, f, fcaVar.e);
        bm6Var.invalidate();
        if (!z) {
            fcaVar.w.setAlpha(fcaVar.J);
        }
        if (fcaVar.J < 0.5f && !z && (dcaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                dcaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                fcaVar.a.b = false;
                fcaVar.Q.i0.invalidate();
            }
            xw7.e().k(xw7.m1, 4);
        }
        fcaVar.L = null;
        bm6Var.invalidate();
        dca dcaVar2 = this.e;
        if (dcaVar2 != null) {
            dcaVar2.run();
        }
    }
}
