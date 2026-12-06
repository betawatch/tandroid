// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class oib extends q38 {
    public boolean d2;
    public final /* synthetic */ kjb e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oib(kjb kjbVar, Context context, boolean z, File file, boolean z2, boolean z3, jjb jjbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ufb ufbVar, int i3, int i4, us6 us6Var, wm0 wm0Var, b83 b83Var, r10 r10Var, zib zibVar) {
        super(context, z, file, z2, z3, jjbVar, activity, i, bitmap, bitmap2, i2, arrayList, ufbVar, i3, i4, us6Var, wm0Var, b83Var, r10Var, zibVar);
        this.e2 = kjbVar;
    }

    @Override // l64
    public final void B(boolean z) {
        kjb kjbVar = this.e2;
        kjbVar.p1.a(true, z, kjbVar.j0);
    }

    @Override // l64
    public final void C() {
        kjb kjbVar = this.e2;
        kjbVar.w1.I0(false);
        kjbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = kjbVar.d1.animate().alpha(0.0f).setDuration(180L);
        n63 n63Var = n63.g;
        duration.setInterpolator(n63Var).start();
        if (kjbVar.h0 != 2) {
            kjbVar.Z0.clearAnimation();
            kjbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(n63Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        kjb kjbVar = this.e2;
        cdc cdcVar = kjbVar.q1;
        if (!z) {
            cdcVar.a(false, z2);
            kjbVar.q1.clearAnimation();
            kjbVar.q1.animate().alpha(0.0f).withEndAction(new p28(this, (byte) 1)).setDuration(180L).setInterpolator(n63.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            cdcVar.setVisibility(0);
            kjbVar.q1.setAlpha(0.0f);
            kjbVar.q1.clearAnimation();
            kjbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(n63.g).start();
        }
    }

    @Override // l64
    public final void d(boolean z) {
        kjb kjbVar = this.e2;
        kjbVar.p1.b(kjbVar.d1.getText());
        kjbVar.p1.a(false, z && this.d2, null);
    }

    @Override // l64
    public final void e(boolean z) {
        n64 n64Var;
        if (!o()) {
            z = false;
        }
        kjb kjbVar = this.e2;
        kjbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = kjbVar.d1.animate().alpha(kjbVar.h0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        n63 n63Var = n63.g;
        duration.setInterpolator(n63Var).start();
        kjbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate = kjbVar.Z0.animate();
        int i = kjbVar.h0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(n63Var).start();
        P0(false, z);
        if (z && (n64Var = this.j0) != null) {
            v0(n64Var);
        }
        N0();
        this.P1 = true;
        this.d2 = false;
    }

    @Override // l64
    public final void f() {
        this.d2 = false;
        P0(o(), false);
        this.e2.p1.a(false, false, null);
    }

    @Override // l64
    public final void g() {
        this.d2 = true;
        this.e2.w1.I0(false);
        P0(false, false);
    }

    @Override // q38
    public final void i0() {
        kjb kjbVar = this.e2;
        kjbVar.d1.f.l();
        kjbVar.l0(0, false, true);
        n64 n64Var = this.j0;
        if (!(n64Var instanceof ktb) || this.k0) {
            return;
        }
        ktb ktbVar = (ktb) n64Var;
        if (ktbVar instanceof qd1) {
            qd1 qd1Var = (qd1) ktbVar;
            qd1Var.z();
            if (qd1Var.E0 == null) {
                return;
            }
        }
        this.k0 = true;
        ktbVar.q();
        View focusedView = ktbVar.getFocusedView();
        focusedView.requestFocus();
        ul.G3(focusedView);
    }

    @Override // l64
    public final void j(boolean z) {
        this.e2.q1.a(z, false);
    }

    @Override // q38
    public final void s0(boolean z) {
        kjb kjbVar = this.e2;
        zib zibVar = kjbVar.Y0;
        if (zibVar != null) {
            zibVar.x(6, z);
            e91 e91Var = kjbVar.k1;
            if (e91Var != null) {
                ((gm8) e91Var.c).a(kjbVar.Y0.j(), true);
            }
        }
        ajb ajbVar = kjbVar.d1;
        if (ajbVar != null) {
            ajbVar.e0 = z;
            ajbVar.M.b(z);
        }
    }

    @Override // l64
    public final void x() {
        this.e2.w1.I0(false);
    }
}
