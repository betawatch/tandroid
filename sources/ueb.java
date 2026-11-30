// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ueb extends h08 {
    public boolean t2;
    public final /* synthetic */ qfb u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ueb(qfb qfbVar, Context context, boolean z, File file, boolean z2, boolean z3, pfb pfbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, zbb zbbVar, int i3, int i4, mq6 mq6Var, tl0 tl0Var, j63 j63Var, n00 n00Var, ffb ffbVar) {
        super(context, z, file, z2, z3, pfbVar, activity, i, bitmap, bitmap2, i2, arrayList, zbbVar, i3, i4, mq6Var, tl0Var, j63Var, n00Var, ffbVar);
        this.u2 = qfbVar;
    }

    @Override // r44
    public final void B(boolean z) {
        qfb qfbVar = this.u2;
        qfbVar.p1.a(true, z, qfbVar.j0);
    }

    @Override // r44
    public final void C() {
        qfb qfbVar = this.u2;
        qfbVar.w1.N0(false);
        qfbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = qfbVar.d1.animate().alpha(0.0f).setDuration(180L);
        v43 v43Var = v43.g;
        duration.setInterpolator(v43Var).start();
        if (qfbVar.h0 != 2) {
            qfbVar.Z0.clearAnimation();
            qfbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(v43Var).start();
        }
        U0(o(), false);
    }

    public final void U0(boolean z, boolean z2) {
        qfb qfbVar = this.u2;
        h9c h9cVar = qfbVar.q1;
        if (!z) {
            h9cVar.a(false, z2);
            qfbVar.q1.clearAnimation();
            qfbVar.q1.animate().alpha(0.0f).withEndAction(new gz7(this, (byte) 1)).setDuration(180L).setInterpolator(v43.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            h9cVar.setVisibility(0);
            qfbVar.q1.setAlpha(0.0f);
            qfbVar.q1.clearAnimation();
            qfbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(v43.g).start();
        }
    }

    @Override // r44
    public final void d(boolean z) {
        qfb qfbVar = this.u2;
        qfbVar.p1.b(qfbVar.d1.getText());
        qfbVar.p1.a(false, z && this.t2, null);
    }

    @Override // r44
    public final void e(boolean z) {
        t44 t44Var;
        if (!o()) {
            z = false;
        }
        qfb qfbVar = this.u2;
        qfbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = qfbVar.d1.animate().alpha(qfbVar.h0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        v43 v43Var = v43.g;
        duration.setInterpolator(v43Var).start();
        qfbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate = qfbVar.Z0.animate();
        int i = qfbVar.h0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(v43Var).start();
        U0(false, z);
        if (z && (t44Var = this.z0) != null) {
            B0(t44Var);
        }
        S0();
        this.f2 = true;
        this.t2 = false;
    }

    @Override // r44
    public final void f() {
        this.t2 = false;
        U0(o(), false);
        this.u2.p1.a(false, false, null);
    }

    @Override // r44
    public final void g() {
        this.t2 = true;
        this.u2.w1.N0(false);
        U0(false, false);
    }

    @Override // r44
    public final void j(boolean z) {
        this.u2.q1.a(z, false);
    }

    @Override // h08
    public final void o0() {
        qfb qfbVar = this.u2;
        qfbVar.d1.f.d();
        qfbVar.l0(0, false, true);
        t44 t44Var = this.z0;
        if (!(t44Var instanceof ppb) || this.A0) {
            return;
        }
        ppb ppbVar = (ppb) t44Var;
        if (ppbVar instanceof nc1) {
            nc1 nc1Var = (nc1) ppbVar;
            nc1Var.z();
            if (nc1Var.E0 == null) {
                return;
            }
        }
        this.A0 = true;
        ppbVar.q();
        View focusedView = ppbVar.getFocusedView();
        focusedView.requestFocus();
        hl.F3(focusedView);
    }

    @Override // r44
    public final void x() {
        this.u2.w1.N0(false);
    }

    @Override // h08
    public final void y0(boolean z) {
        qfb qfbVar = this.u2;
        ffb ffbVar = qfbVar.Y0;
        if (ffbVar != null) {
            ffbVar.x(6, z);
            b81 b81Var = qfbVar.k1;
            if (b81Var != null) {
                ((wi8) b81Var.c).a(qfbVar.Y0.j(), true);
            }
        }
        gfb gfbVar = qfbVar.d1;
        if (gfbVar != null) {
            gfbVar.e0 = z;
            gfbVar.M.b(z);
        }
    }
}
