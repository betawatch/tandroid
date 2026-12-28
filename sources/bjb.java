// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class bjb extends y58 {
    public boolean j2;
    public final /* synthetic */ xjb k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bjb(xjb xjbVar, Context context, boolean z, File file, boolean z2, boolean z3, wjb wjbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, kgb kgbVar, int i3, int i4, nu6 nu6Var, tn0 tn0Var, x73 x73Var, p20 p20Var, mjb mjbVar) {
        super(context, z, file, z2, z3, wjbVar, activity, i, bitmap, bitmap2, i2, arrayList, kgbVar, i3, i4, nu6Var, tn0Var, x73Var, p20Var, mjbVar);
        this.k2 = xjbVar;
    }

    @Override // l74
    public final void B(boolean z) {
        xjb xjbVar = this.k2;
        xjbVar.s1.a(true, z, xjbVar.m0);
    }

    @Override // l74
    public final void C() {
        xjb xjbVar = this.k2;
        xjbVar.z1.I0(false);
        xjbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = xjbVar.g1.animate().alpha(0.0f).setDuration(180L);
        h63 h63Var = h63.g;
        duration.setInterpolator(h63Var).start();
        if (xjbVar.k0 != 2) {
            xjbVar.c1.clearAnimation();
            xjbVar.c1.animate().alpha(0.0f).setDuration(180L).setInterpolator(h63Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        xjb xjbVar = this.k2;
        r0f r0fVar = xjbVar.t1;
        if (!z) {
            r0fVar.a(false, z2);
            xjbVar.t1.clearAnimation();
            xjbVar.t1.animate().alpha(0.0f).withEndAction(new w48(this, (byte) 1)).setDuration(180L).setInterpolator(h63.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            r0fVar.setVisibility(0);
            xjbVar.t1.setAlpha(0.0f);
            xjbVar.t1.clearAnimation();
            xjbVar.t1.animate().alpha(1.0f).setDuration(180L).setInterpolator(h63.g).start();
        }
    }

    @Override // l74
    public final void d(boolean z) {
        xjb xjbVar = this.k2;
        xjbVar.s1.b(xjbVar.g1.getText());
        xjbVar.s1.a(false, z && this.j2, null);
    }

    @Override // l74
    public final void e(boolean z) {
        n74 n74Var;
        if (!o()) {
            z = false;
        }
        xjb xjbVar = this.k2;
        xjbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = xjbVar.g1.animate().alpha(xjbVar.k0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        h63 h63Var = h63.g;
        duration.setInterpolator(h63Var).start();
        xjbVar.c1.clearAnimation();
        ViewPropertyAnimator animate = xjbVar.c1.animate();
        int i = xjbVar.k0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(h63Var).start();
        P0(false, z);
        if (z && (n74Var = this.n0) != null) {
            v0(n74Var);
        }
        N0();
        this.V1 = true;
        this.j2 = false;
    }

    @Override // l74
    public final void f() {
        this.j2 = false;
        P0(o(), false);
        this.k2.s1.a(false, false, null);
    }

    @Override // l74
    public final void g() {
        this.j2 = true;
        this.k2.z1.I0(false);
        P0(false, false);
    }

    @Override // y58
    public final void i0() {
        xjb xjbVar = this.k2;
        xjbVar.g1.f.l();
        xjbVar.l0(0, false, true);
        n74 n74Var = this.n0;
        if (!(n74Var instanceof tge) || this.o0) {
            return;
        }
        tge tgeVar = (tge) n74Var;
        if (tgeVar instanceof ae1) {
            ae1 ae1Var = (ae1) tgeVar;
            ae1Var.z();
            if (ae1Var.H0 == null) {
                return;
            }
        }
        this.o0 = true;
        tgeVar.q();
        View focusedView = tgeVar.getFocusedView();
        focusedView.requestFocus();
        nm.J3(focusedView);
    }

    @Override // l74
    public final void j(boolean z) {
        this.k2.t1.a(z, false);
    }

    @Override // y58
    public final void s0(boolean z) {
        xjb xjbVar = this.k2;
        mjb mjbVar = xjbVar.b1;
        if (mjbVar != null) {
            mjbVar.x(6, z);
            t91 t91Var = xjbVar.n1;
            if (t91Var != null) {
                ((xn8) t91Var.c).a(xjbVar.b1.j(), true);
            }
        }
        njb njbVar = xjbVar.g1;
        if (njbVar != null) {
            njbVar.h0 = z;
            njbVar.P.b(z);
        }
    }

    @Override // l74
    public final void x() {
        this.k2.z1.I0(false);
    }
}
