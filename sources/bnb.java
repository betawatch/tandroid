// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class bnb extends l78 {
    public boolean g2;
    public final /* synthetic */ xnb h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bnb(xnb xnbVar, Context context, boolean z, File file, boolean z2, boolean z3, wnb wnbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, hkb hkbVar, int i3, int i4, ov6 ov6Var, an0 an0Var, n83 n83Var, v10 v10Var, nnb nnbVar) {
        super(context, z, file, z2, z3, wnbVar, activity, i, bitmap, bitmap2, i2, arrayList, hkbVar, i3, i4, ov6Var, an0Var, n83Var, v10Var, nnbVar);
        this.h2 = xnbVar;
    }

    @Override // c74
    public final void B(boolean z) {
        xnb xnbVar = this.h2;
        xnbVar.p1.a(true, z, xnbVar.j0);
    }

    @Override // c74
    public final void C() {
        xnb xnbVar = this.h2;
        xnbVar.w1.I0(false);
        xnbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = xnbVar.d1.animate().alpha(0.0f).setDuration(180L);
        a73 a73Var = a73.g;
        duration.setInterpolator(a73Var).start();
        if (xnbVar.h0 != 2) {
            xnbVar.Z0.clearAnimation();
            xnbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(a73Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        xnb xnbVar = this.h2;
        kic kicVar = xnbVar.q1;
        if (!z) {
            kicVar.a(false, z2);
            xnbVar.q1.clearAnimation();
            xnbVar.q1.animate().alpha(0.0f).withEndAction(new i68(this, (byte) 1)).setDuration(180L).setInterpolator(a73.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            kicVar.setVisibility(0);
            xnbVar.q1.setAlpha(0.0f);
            xnbVar.q1.clearAnimation();
            xnbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(a73.g).start();
        }
    }

    @Override // c74
    public final void d(boolean z) {
        xnb xnbVar = this.h2;
        xnbVar.p1.b(xnbVar.d1.getText());
        xnbVar.p1.a(false, z && this.g2, null);
    }

    @Override // c74
    public final void e(boolean z) {
        e74 e74Var;
        if (!o()) {
            z = false;
        }
        xnb xnbVar = this.h2;
        xnbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = xnbVar.d1.animate().alpha(xnbVar.h0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        a73 a73Var = a73.g;
        duration.setInterpolator(a73Var).start();
        xnbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate = xnbVar.Z0.animate();
        int i = xnbVar.h0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(a73Var).start();
        P0(false, z);
        if (z && (e74Var = this.k0) != null) {
            v0(e74Var);
        }
        N0();
        this.S1 = true;
        this.g2 = false;
    }

    @Override // c74
    public final void f() {
        this.g2 = false;
        P0(o(), false);
        this.h2.p1.a(false, false, null);
    }

    @Override // c74
    public final void g() {
        this.g2 = true;
        this.h2.w1.I0(false);
        P0(false, false);
    }

    @Override // l78
    public final void i0() {
        xnb xnbVar = this.h2;
        xnbVar.d1.f.l();
        xnbVar.l0(0, false, true);
        e74 e74Var = this.k0;
        if (!(e74Var instanceof hyb) || this.l0) {
            return;
        }
        hyb hybVar = (hyb) e74Var;
        if (hybVar instanceof vd1) {
            vd1 vd1Var = (vd1) hybVar;
            vd1Var.z();
            if (vd1Var.E0 == null) {
                return;
            }
        }
        this.l0 = true;
        hybVar.q();
        View focusedView = hybVar.getFocusedView();
        focusedView.requestFocus();
        bm.I3(focusedView);
    }

    @Override // c74
    public final void j(boolean z) {
        this.h2.q1.a(z, false);
    }

    @Override // l78
    public final void s0(boolean z) {
        xnb xnbVar = this.h2;
        nnb nnbVar = xnbVar.Y0;
        if (nnbVar != null) {
            nnbVar.x(6, z);
            k91 k91Var = xnbVar.k1;
            if (k91Var != null) {
                ((zp8) k91Var.c).a(xnbVar.Y0.j(), true);
            }
        }
        onb onbVar = xnbVar.d1;
        if (onbVar != null) {
            onbVar.e0 = z;
            onbVar.M.b(z);
        }
    }

    @Override // c74
    public final void x() {
        this.h2.w1.I0(false);
    }
}
