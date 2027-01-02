// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ha5 extends nd5 {
    public final /* synthetic */ vb5 U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha5(vb5 vb5Var, LaunchActivity launchActivity, mx mxVar, pv pvVar, ArrayList arrayList, jc2 jc2Var, vb5 vb5Var2) {
        super(launchActivity, mxVar, pvVar, arrayList, jc2Var, vb5Var2);
        this.U0 = vb5Var;
    }

    @Override // nd5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // nd5
    public final void g(boolean z) {
        vb5 vb5Var = this.U0;
        kz0 kz0Var = vb5Var.G1;
        mx mxVar = vb5Var.I1;
        ac5 ac5Var = vb5Var.g4;
        ha5 ha5Var = vb5Var.S3;
        pv pvVar = vb5Var.d4;
        vb5Var.k2 = z;
        if (vb5.u5) {
            if (z || !ha5Var.b) {
                return;
            }
            vb5Var.f4.H(vb5Var.e4, false, true);
            return;
        }
        if (z) {
            vb5Var.b2[0].d(false, 1);
            ha5Var.O0[0].d(false, 2);
            if (!ha5Var.b) {
                mxVar.setVisibility(0);
                kz0Var.setVisibility(0);
            }
            vb5Var.H1(true, false);
            vb5Var.n1.requestLayout();
            if (pvVar.getVisibility() != 0) {
                pvVar.setVisibility(0);
                ac5Var.F(pvVar, true);
                ac5Var.G(pvVar, false);
            } else {
                ac5Var.F(pvVar, true);
                vb5Var.z0(true);
            }
        } else {
            if (ha5Var.b) {
                kz0Var.setVisibility(8);
                mxVar.setVisibility(8);
            } else {
                pvVar.setVisibility(8);
                ac5Var.F(pvVar, false);
            }
            if (pvVar.getVisibility() == 0) {
                for (int i = 0; i < pvVar.getChildCount(); i++) {
                    View childAt = pvVar.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((zb5) childAt).setProgressToFullscreen(ha5Var.c);
                }
            }
        }
        vb5Var.z4.setVisibility(z ? 0 : 8);
        if (vb5Var.k2) {
            return;
        }
        vb5Var.z0(true);
    }

    @Override // nd5
    public final void j() {
        invalidate();
        vb5 vb5Var = this.U0;
        float f = vb5Var.M3;
        ha5 ha5Var = vb5Var.S3;
        vb5Var.I0 = pm.U0(Math.max(f, ha5Var == null ? 0.0f : ha5Var.c), 1.0f, eve.v0(null, eve.Sg, false), eve.v0(null, eve.Pg, false));
        vb5Var.b.invalidate();
        vb5Var.q1(vb5Var.M3);
    }
}
