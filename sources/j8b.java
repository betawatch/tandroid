// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class j8b extends q08 {
    public boolean j2;
    public final /* synthetic */ e9b k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8b(e9b e9bVar, Context context, boolean z, File file, boolean z2, boolean z3, d9b d9bVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, s5b s5bVar, int i3, int i4, op6 op6Var, kn0 kn0Var, e53 e53Var, j20 j20Var, u8b u8bVar) {
        super(context, z, file, z2, z3, d9bVar, activity, i, bitmap, bitmap2, i2, arrayList, s5bVar, i3, i4, op6Var, kn0Var, e53Var, j20Var, u8bVar);
        this.k2 = e9bVar;
    }

    @Override // w34
    public final void B(boolean z) {
        e9b e9bVar = this.k2;
        e9bVar.s1.a(true, z, e9bVar.m0);
    }

    @Override // w34
    public final void C() {
        e9b e9bVar = this.k2;
        e9bVar.z1.I0(false);
        e9bVar.g1.clearAnimation();
        ViewPropertyAnimator duration = e9bVar.g1.animate().alpha(0.0f).setDuration(180L);
        q33 q33Var = q33.g;
        duration.setInterpolator(q33Var).start();
        if (e9bVar.k0 != 2) {
            e9bVar.c1.clearAnimation();
            e9bVar.c1.animate().alpha(0.0f).setDuration(180L).setInterpolator(q33Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        e9b e9bVar = this.k2;
        rcf rcfVar = e9bVar.t1;
        if (!z) {
            rcfVar.a(false, z2);
            e9bVar.t1.clearAnimation();
            e9bVar.t1.animate().alpha(0.0f).withEndAction(new pz7(this, (byte) 1)).setDuration(180L).setInterpolator(q33.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            rcfVar.setVisibility(0);
            e9bVar.t1.setAlpha(0.0f);
            e9bVar.t1.clearAnimation();
            e9bVar.t1.animate().alpha(1.0f).setDuration(180L).setInterpolator(q33.g).start();
        }
    }

    @Override // w34
    public final void d(boolean z) {
        e9b e9bVar = this.k2;
        e9bVar.s1.b(e9bVar.g1.getText());
        e9bVar.s1.a(false, z && this.j2, null);
    }

    @Override // w34
    public final void e(boolean z) {
        y34 y34Var;
        if (!o()) {
            z = false;
        }
        e9b e9bVar = this.k2;
        e9bVar.g1.clearAnimation();
        ViewPropertyAnimator duration = e9bVar.g1.animate().alpha(e9bVar.k0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        q33 q33Var = q33.g;
        duration.setInterpolator(q33Var).start();
        e9bVar.c1.clearAnimation();
        ViewPropertyAnimator animate = e9bVar.c1.animate();
        int i = e9bVar.k0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(q33Var).start();
        P0(false, z);
        if (z && (y34Var = this.n0) != null) {
            v0(y34Var);
        }
        N0();
        this.V1 = true;
        this.j2 = false;
    }

    @Override // w34
    public final void f() {
        this.j2 = false;
        P0(o(), false);
        this.k2.s1.a(false, false, null);
    }

    @Override // w34
    public final void g() {
        this.j2 = true;
        this.k2.z1.I0(false);
        P0(false, false);
    }

    @Override // q08
    public final void i0() {
        e9b e9bVar = this.k2;
        e9bVar.g1.f.l();
        e9bVar.l0(0, false, true);
        y34 y34Var = this.n0;
        if (!(y34Var instanceof wse) || this.o0) {
            return;
        }
        wse wseVar = (wse) y34Var;
        if (wseVar instanceof gd1) {
            gd1 gd1Var = (gd1) wseVar;
            gd1Var.z();
            if (gd1Var.H0 == null) {
                return;
            }
        }
        this.o0 = true;
        wseVar.q();
        View focusedView = wseVar.getFocusedView();
        focusedView.requestFocus();
        pm.J3(focusedView);
    }

    @Override // w34
    public final void j(boolean z) {
        this.k2.t1.a(z, false);
    }

    @Override // q08
    public final void s0(boolean z) {
        e9b e9bVar = this.k2;
        u8b u8bVar = e9bVar.b1;
        if (u8bVar != null) {
            u8bVar.x(6, z);
            c91 c91Var = e9bVar.n1;
            if (c91Var != null) {
                ((bi8) c91Var.c).a(e9bVar.b1.j(), true);
            }
        }
        v8b v8bVar = e9bVar.g1;
        if (v8bVar != null) {
            v8bVar.h0 = z;
            v8bVar.P.b(z);
        }
    }

    @Override // w34
    public final void x() {
        this.k2.z1.I0(false);
    }
}
