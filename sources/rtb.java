// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rtb extends sc8 {
    public boolean j2;
    public final /* synthetic */ nub k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rtb(nub nubVar, Context context, boolean z, File file, boolean z2, boolean z3, mub mubVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, vqb vqbVar, int i3, int i4, x07 x07Var, po0 po0Var, ta3 ta3Var, e30 e30Var, cub cubVar) {
        super(context, z, file, z2, z3, mubVar, activity, i, bitmap, bitmap2, i2, arrayList, vqbVar, i3, i4, x07Var, po0Var, ta3Var, e30Var, cubVar);
        this.k2 = nubVar;
    }

    @Override // ab4
    public final void B(boolean z) {
        nub nubVar = this.k2;
        nubVar.s1.a(true, z, nubVar.m0);
    }

    @Override // ab4
    public final void C() {
        nub nubVar = this.k2;
        nubVar.z1.I0(false);
        nubVar.g1.clearAnimation();
        ViewPropertyAnimator duration = nubVar.g1.animate().alpha(0.0f).setDuration(180L);
        c93 c93Var = c93.g;
        duration.setInterpolator(c93Var).start();
        if (nubVar.k0 != 2) {
            nubVar.c1.clearAnimation();
            nubVar.c1.animate().alpha(0.0f).setDuration(180L).setInterpolator(c93Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        nub nubVar = this.k2;
        i8e i8eVar = nubVar.t1;
        if (!z) {
            i8eVar.a(false, z2);
            nubVar.t1.clearAnimation();
            nubVar.t1.animate().alpha(0.0f).withEndAction(new qb8(this, (byte) 1)).setDuration(180L).setInterpolator(c93.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            i8eVar.setVisibility(0);
            nubVar.t1.setAlpha(0.0f);
            nubVar.t1.clearAnimation();
            nubVar.t1.animate().alpha(1.0f).setDuration(180L).setInterpolator(c93.g).start();
        }
    }

    @Override // ab4
    public final void d(boolean z) {
        nub nubVar = this.k2;
        nubVar.s1.b(nubVar.g1.getText());
        nubVar.s1.a(false, z && this.j2, null);
    }

    @Override // ab4
    public final void e(boolean z) {
        cb4 cb4Var;
        if (!o()) {
            z = false;
        }
        nub nubVar = this.k2;
        nubVar.g1.clearAnimation();
        ViewPropertyAnimator duration = nubVar.g1.animate().alpha(nubVar.k0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        c93 c93Var = c93.g;
        duration.setInterpolator(c93Var).start();
        nubVar.c1.clearAnimation();
        ViewPropertyAnimator animate = nubVar.c1.animate();
        int i = nubVar.k0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(c93Var).start();
        P0(false, z);
        if (z && (cb4Var = this.n0) != null) {
            v0(cb4Var);
        }
        N0();
        this.V1 = true;
        this.j2 = false;
    }

    @Override // ab4
    public final void f() {
        this.j2 = false;
        P0(o(), false);
        this.k2.s1.a(false, false, null);
    }

    @Override // ab4
    public final void g() {
        this.j2 = true;
        this.k2.z1.I0(false);
        P0(false, false);
    }

    @Override // sc8
    public final void i0() {
        nub nubVar = this.k2;
        nubVar.g1.f.l();
        nubVar.l0(0, false, true);
        cb4 cb4Var = this.n0;
        if (!(cb4Var instanceof ynd) || this.o0) {
            return;
        }
        ynd yndVar = (ynd) cb4Var;
        if (yndVar instanceof if1) {
            if1 if1Var = (if1) yndVar;
            if1Var.z();
            if (if1Var.H0 == null) {
                return;
            }
        }
        this.o0 = true;
        yndVar.q();
        View focusedView = yndVar.getFocusedView();
        focusedView.requestFocus();
        an.J3(focusedView);
    }

    @Override // ab4
    public final void j(boolean z) {
        this.k2.t1.a(z, false);
    }

    @Override // sc8
    public final void s0(boolean z) {
        nub nubVar = this.k2;
        cub cubVar = nubVar.b1;
        if (cubVar != null) {
            cubVar.x(6, z);
            xa1 xa1Var = nubVar.n1;
            if (xa1Var != null) {
                ((hv8) xa1Var.c).a(nubVar.b1.j(), true);
            }
        }
        dub dubVar = nubVar.g1;
        if (dubVar != null) {
            dubVar.h0 = z;
            dubVar.P.b(z);
        }
    }

    @Override // ab4
    public final void x() {
        this.k2.z1.I0(false);
    }
}
