// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class sdb extends g38 {
    public boolean j2;
    public final /* synthetic */ neb k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdb(neb nebVar, Context context, boolean z, File file, boolean z2, boolean z3, meb mebVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, bbb bbbVar, int i3, int i4, wr6 wr6Var, nn0 nn0Var, j63 j63Var, k20 k20Var, deb debVar) {
        super(context, z, file, z2, z3, mebVar, activity, i, bitmap, bitmap2, i2, arrayList, bbbVar, i3, i4, wr6Var, nn0Var, j63Var, k20Var, debVar);
        this.k2 = nebVar;
    }

    @Override // n54
    public final void B(boolean z) {
        neb nebVar = this.k2;
        nebVar.s1.a(true, z, nebVar.m0);
    }

    @Override // n54
    public final void C() {
        neb nebVar = this.k2;
        nebVar.z1.I0(false);
        nebVar.g1.clearAnimation();
        ViewPropertyAnimator duration = nebVar.g1.animate().alpha(0.0f).setDuration(180L);
        t43 t43Var = t43.g;
        duration.setInterpolator(t43Var).start();
        if (nebVar.k0 != 2) {
            nebVar.c1.clearAnimation();
            nebVar.c1.animate().alpha(0.0f).setDuration(180L).setInterpolator(t43Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        neb nebVar = this.k2;
        qcf qcfVar = nebVar.t1;
        if (!z) {
            qcfVar.a(false, z2);
            nebVar.t1.clearAnimation();
            nebVar.t1.animate().alpha(0.0f).withEndAction(new f28(this, (byte) 1)).setDuration(180L).setInterpolator(t43.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            qcfVar.setVisibility(0);
            nebVar.t1.setAlpha(0.0f);
            nebVar.t1.clearAnimation();
            nebVar.t1.animate().alpha(1.0f).setDuration(180L).setInterpolator(t43.g).start();
        }
    }

    @Override // n54
    public final void d(boolean z) {
        neb nebVar = this.k2;
        nebVar.s1.b(nebVar.g1.getText());
        nebVar.s1.a(false, z && this.j2, null);
    }

    @Override // n54
    public final void e(boolean z) {
        p54 p54Var;
        if (!o()) {
            z = false;
        }
        neb nebVar = this.k2;
        nebVar.g1.clearAnimation();
        ViewPropertyAnimator duration = nebVar.g1.animate().alpha(nebVar.k0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        t43 t43Var = t43.g;
        duration.setInterpolator(t43Var).start();
        nebVar.c1.clearAnimation();
        ViewPropertyAnimator animate = nebVar.c1.animate();
        int i = nebVar.k0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(t43Var).start();
        P0(false, z);
        if (z && (p54Var = this.n0) != null) {
            v0(p54Var);
        }
        N0();
        this.V1 = true;
        this.j2 = false;
    }

    @Override // n54
    public final void f() {
        this.j2 = false;
        P0(o(), false);
        this.k2.s1.a(false, false, null);
    }

    @Override // n54
    public final void g() {
        this.j2 = true;
        this.k2.z1.I0(false);
        P0(false, false);
    }

    @Override // g38
    public final void i0() {
        neb nebVar = this.k2;
        nebVar.g1.f.l();
        nebVar.l0(0, false, true);
        p54 p54Var = this.n0;
        if (!(p54Var instanceof rse) || this.o0) {
            return;
        }
        rse rseVar = (rse) p54Var;
        if (rseVar instanceof md1) {
            md1 md1Var = (md1) rseVar;
            md1Var.z();
            if (md1Var.H0 == null) {
                return;
            }
        }
        this.o0 = true;
        rseVar.q();
        View focusedView = rseVar.getFocusedView();
        focusedView.requestFocus();
        pm.J3(focusedView);
    }

    @Override // n54
    public final void j(boolean z) {
        this.k2.t1.a(z, false);
    }

    @Override // g38
    public final void s0(boolean z) {
        neb nebVar = this.k2;
        deb debVar = nebVar.b1;
        if (debVar != null) {
            debVar.x(6, z);
            i91 i91Var = nebVar.n1;
            if (i91Var != null) {
                ((vk8) i91Var.c).a(nebVar.b1.j(), true);
            }
        }
        eeb eebVar = nebVar.g1;
        if (eebVar != null) {
            eebVar.h0 = z;
            eebVar.P.b(z);
        }
    }

    @Override // n54
    public final void x() {
        this.k2.z1.I0(false);
    }
}
