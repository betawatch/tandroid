// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq1 implements sl8, ty7, ud, ub2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ eq1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        hw1 hw1Var = this.b;
        kbd R6 = hw1Var.R6(kbdVar);
        xv5 I0 = am.I0(R6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (hw1Var.Pb != i || hw1Var.Qb != i2) {
            hw1Var.Pb = i;
            hw1Var.Qb = i2;
            hw1Var.m1.requestLayout();
        }
        hw1Var.w.j(R6);
        jd jdVar = hw1Var.Z3;
        if (jdVar != null) {
            jdVar.setPadding(i, 0, i2, 0);
        }
        hw1Var.A5();
        hw1Var.E5();
        hw1Var.P7();
        boolean p = R6.a.p(8);
        if (hw1Var.Ob != p) {
            hw1Var.Ob = p;
            hw1Var.m1.K();
        }
        rs1 rs1Var = hw1Var.F1;
        if (rs1Var != null) {
            qpc.b(rs1Var, R6);
        }
        return kbd.b;
    }

    @Override // ub2
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 3:
                hw1Var.s8(document);
                break;
            default:
                hw1Var.t8(document);
                break;
        }
    }

    @Override // sl8
    public final void b(float[] fArr) {
        hw1 hw1Var = this.b;
        fArr[1] = hw1Var.A0.getBottom() - hw1Var.eb;
        fArr[0] = (hw1Var.A0.getTop() + hw1Var.R9) - am.M(4.0f);
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    hw1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                hw1Var.presentFragment(new tfc(6, null));
                break;
        }
    }
}
