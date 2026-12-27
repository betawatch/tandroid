// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qub extends sd8 {
    public boolean j2;
    public final /* synthetic */ lvb k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qub(lvb lvbVar, Context context, boolean z, File file, boolean z2, boolean z3, kvb kvbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, urb urbVar, int i3, int i4, l17 l17Var, po0 po0Var, ua3 ua3Var, e30 e30Var, bvb bvbVar) {
        super(context, z, file, z2, z3, kvbVar, activity, i, bitmap, bitmap2, i2, arrayList, urbVar, i3, i4, l17Var, po0Var, ua3Var, e30Var, bvbVar);
        this.k2 = lvbVar;
    }

    @Override // bb4
    public final void B(boolean z) {
        lvb lvbVar = this.k2;
        lvbVar.s1.a(true, z, lvbVar.m0);
    }

    @Override // bb4
    public final void C() {
        lvb lvbVar = this.k2;
        lvbVar.z1.I0(false);
        lvbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = lvbVar.g1.animate().alpha(0.0f).setDuration(180L);
        d93 d93Var = d93.g;
        duration.setInterpolator(d93Var).start();
        if (lvbVar.k0 != 2) {
            lvbVar.c1.clearAnimation();
            lvbVar.c1.animate().alpha(0.0f).setDuration(180L).setInterpolator(d93Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        lvb lvbVar = this.k2;
        u9e u9eVar = lvbVar.t1;
        if (!z) {
            u9eVar.a(false, z2);
            lvbVar.t1.clearAnimation();
            lvbVar.t1.animate().alpha(0.0f).withEndAction(new qc8(this, (byte) 1)).setDuration(180L).setInterpolator(d93.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            u9eVar.setVisibility(0);
            lvbVar.t1.setAlpha(0.0f);
            lvbVar.t1.clearAnimation();
            lvbVar.t1.animate().alpha(1.0f).setDuration(180L).setInterpolator(d93.g).start();
        }
    }

    @Override // bb4
    public final void d(boolean z) {
        lvb lvbVar = this.k2;
        lvbVar.s1.b(lvbVar.g1.getText());
        lvbVar.s1.a(false, z && this.j2, null);
    }

    @Override // bb4
    public final void e(boolean z) {
        db4 db4Var;
        if (!o()) {
            z = false;
        }
        lvb lvbVar = this.k2;
        lvbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = lvbVar.g1.animate().alpha(lvbVar.k0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        d93 d93Var = d93.g;
        duration.setInterpolator(d93Var).start();
        lvbVar.c1.clearAnimation();
        ViewPropertyAnimator animate = lvbVar.c1.animate();
        int i = lvbVar.k0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(d93Var).start();
        P0(false, z);
        if (z && (db4Var = this.n0) != null) {
            v0(db4Var);
        }
        N0();
        this.V1 = true;
        this.j2 = false;
    }

    @Override // bb4
    public final void f() {
        this.j2 = false;
        P0(o(), false);
        this.k2.s1.a(false, false, null);
    }

    @Override // bb4
    public final void g() {
        this.j2 = true;
        this.k2.z1.I0(false);
        P0(false, false);
    }

    @Override // sd8
    public final void i0() {
        lvb lvbVar = this.k2;
        lvbVar.g1.f.l();
        lvbVar.l0(0, false, true);
        db4 db4Var = this.n0;
        if (!(db4Var instanceof hpd) || this.o0) {
            return;
        }
        hpd hpdVar = (hpd) db4Var;
        if (hpdVar instanceof jf1) {
            jf1 jf1Var = (jf1) hpdVar;
            jf1Var.z();
            if (jf1Var.H0 == null) {
                return;
            }
        }
        this.o0 = true;
        hpdVar.q();
        View focusedView = hpdVar.getFocusedView();
        focusedView.requestFocus();
        an.J3(focusedView);
    }

    @Override // bb4
    public final void j(boolean z) {
        this.k2.t1.a(z, false);
    }

    @Override // sd8
    public final void s0(boolean z) {
        lvb lvbVar = this.k2;
        bvb bvbVar = lvbVar.b1;
        if (bvbVar != null) {
            bvbVar.x(6, z);
            ya1 ya1Var = lvbVar.n1;
            if (ya1Var != null) {
                ((hw8) ya1Var.c).a(lvbVar.b1.j(), true);
            }
        }
        cvb cvbVar = lvbVar.g1;
        if (cvbVar != null) {
            cvbVar.h0 = z;
            cvbVar.P.b(z);
        }
    }

    @Override // bb4
    public final void x() {
        this.k2.z1.I0(false);
    }
}
