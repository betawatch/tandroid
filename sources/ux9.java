// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux9 implements vu7, te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx9 b;

    public /* synthetic */ ux9(yx9 yx9Var, byte b) {
        this.a = b;
        this.b = yx9Var;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        yx9 yx9Var = this.b;
        switch (b) {
            case 1:
                bf bfVar2 = yx9Var.h0;
                if (bfVar2 != null) {
                    bfVar2.dismiss();
                    break;
                }
                break;
            default:
                bf bfVar3 = yx9Var.h0;
                if (bfVar3 != null) {
                    bfVar3.dismiss();
                    yx9Var.h0 = null;
                }
                yx9Var.dismiss();
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        wr5 J0 = pm.J0(mbgVar, false);
        yx9 yx9Var = this.b;
        yx9Var.e = J0;
        yx9Var.c.setPadding(J0.a, J0.b, J0.c, J0.d);
        yx9Var.b.requestLayout();
        return mbg.b;
    }
}
