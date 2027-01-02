// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip1 implements qu1, wk4, qg8, vu7, te, p92 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ ip1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // qg8
    public final void a(float[] fArr) {
        ku1 ku1Var = this.b;
        fArr[1] = ku1Var.E0.getBottom() - ku1Var.kb;
        fArr[0] = (ku1Var.E0.getTop() + ku1Var.Y9) - pm.M(4.0f);
    }

    @Override // p92
    public final void b(dsb dsbVar) {
        this.b.C8(dsbVar);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 4:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ku1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                ku1Var.presentFragment(new mef(6, null));
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        ku1 ku1Var = this.b;
        mbg a7 = ku1Var.a7(mbgVar);
        wr5 J0 = pm.J0(a7, false);
        int i = J0.a;
        int i2 = J0.c;
        if (ku1Var.Vb != i || ku1Var.Wb != i2) {
            ku1Var.Vb = i;
            ku1Var.Wb = i2;
            ku1Var.q1.requestLayout();
        }
        ku1Var.w.j(a7);
        ke keVar = ku1Var.d4;
        if (keVar != null) {
            keVar.setPadding(i, 0, i2, 0);
        }
        ku1Var.G5();
        ku1Var.K5();
        ku1Var.X7();
        boolean p = a7.a.p(8);
        if (ku1Var.Ub != p) {
            ku1Var.Ub = p;
            ku1Var.q1.K();
        }
        lr1 lr1Var = ku1Var.J1;
        if (lr1Var != null) {
            eqf.b(lr1Var, a7);
        }
        return mbg.b;
    }

    @Override // wk4
    public final boolean run() {
        ku1 ku1Var = this.b;
        if (ku1Var.h != null || ku1Var.i8()) {
            return true;
        }
        long a = ku1Var.a();
        return a == 777000 || a == 489000;
    }
}
