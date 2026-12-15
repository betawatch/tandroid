// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class rkb extends o58 {
    public boolean e2;
    public final /* synthetic */ nlb f2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rkb(nlb nlbVar, Context context, boolean z, File file, boolean z2, boolean z3, mlb mlbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, whb whbVar, int i3, int i4, iu6 iu6Var, cn0 cn0Var, s83 s83Var, v10 v10Var, clb clbVar) {
        super(context, z, file, z2, z3, mlbVar, activity, i, bitmap, bitmap2, i2, arrayList, whbVar, i3, i4, iu6Var, cn0Var, s83Var, v10Var, clbVar);
        this.f2 = nlbVar;
    }

    @Override // c74
    public final void B(boolean z) {
        nlb nlbVar = this.f2;
        nlbVar.p1.a(true, z, nlbVar.j0);
    }

    @Override // c74
    public final void C() {
        nlb nlbVar = this.f2;
        nlbVar.w1.I0(false);
        nlbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = nlbVar.d1.animate().alpha(0.0f).setDuration(180L);
        f73 f73Var = f73.g;
        duration.setInterpolator(f73Var).start();
        if (nlbVar.h0 != 2) {
            nlbVar.Z0.clearAnimation();
            nlbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(f73Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        nlb nlbVar = this.f2;
        kfc kfcVar = nlbVar.q1;
        if (!z) {
            kfcVar.a(false, z2);
            nlbVar.q1.clearAnimation();
            nlbVar.q1.animate().alpha(0.0f).withEndAction(new m48(this, (byte) 1)).setDuration(180L).setInterpolator(f73.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            kfcVar.setVisibility(0);
            nlbVar.q1.setAlpha(0.0f);
            nlbVar.q1.clearAnimation();
            nlbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.g).start();
        }
    }

    @Override // c74
    public final void d(boolean z) {
        nlb nlbVar = this.f2;
        nlbVar.p1.b(nlbVar.d1.getText());
        nlbVar.p1.a(false, z && this.e2, null);
    }

    @Override // c74
    public final void e(boolean z) {
        e74 e74Var;
        if (!o()) {
            z = false;
        }
        nlb nlbVar = this.f2;
        nlbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = nlbVar.d1.animate().alpha(nlbVar.h0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        f73 f73Var = f73.g;
        duration.setInterpolator(f73Var).start();
        nlbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate = nlbVar.Z0.animate();
        int i = nlbVar.h0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(f73Var).start();
        P0(false, z);
        if (z && (e74Var = this.k0) != null) {
            v0(e74Var);
        }
        N0();
        this.Q1 = true;
        this.e2 = false;
    }

    @Override // c74
    public final void f() {
        this.e2 = false;
        P0(o(), false);
        this.f2.p1.a(false, false, null);
    }

    @Override // c74
    public final void g() {
        this.e2 = true;
        this.f2.w1.I0(false);
        P0(false, false);
    }

    @Override // o58
    public final void i0() {
        nlb nlbVar = this.f2;
        nlbVar.d1.f.l();
        nlbVar.l0(0, false, true);
        e74 e74Var = this.k0;
        if (!(e74Var instanceof pvb) || this.l0) {
            return;
        }
        pvb pvbVar = (pvb) e74Var;
        if (pvbVar instanceof yd1) {
            yd1 yd1Var = (yd1) pvbVar;
            yd1Var.z();
            if (yd1Var.E0 == null) {
                return;
            }
        }
        this.l0 = true;
        pvbVar.q();
        View focusedView = pvbVar.getFocusedView();
        focusedView.requestFocus();
        bm.H3(focusedView);
    }

    @Override // c74
    public final void j(boolean z) {
        this.f2.q1.a(z, false);
    }

    @Override // o58
    public final void s0(boolean z) {
        nlb nlbVar = this.f2;
        clb clbVar = nlbVar.Y0;
        if (clbVar != null) {
            clbVar.x(6, z);
            n91 n91Var = nlbVar.k1;
            if (n91Var != null) {
                ((do8) n91Var.c).a(nlbVar.Y0.j(), true);
            }
        }
        dlb dlbVar = nlbVar.d1;
        if (dlbVar != null) {
            dlbVar.e0 = z;
            dlbVar.M.b(z);
        }
    }

    @Override // c74
    public final void x() {
        this.f2.w1.I0(false);
    }
}
