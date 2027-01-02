// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn7 implements e79, vu7 {
    public final /* synthetic */ eo7 a;

    public /* synthetic */ bn7(eo7 eo7Var) {
        this.a = eo7Var;
    }

    @Override // e79
    public final void b() {
        this.a.m2();
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        wr5 J0 = pm.J0(mbgVar, false);
        int i = J0.d;
        eo7 eo7Var = this.a;
        eo7Var.K = i;
        eo7Var.T = mbgVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        eo7Var.h2(false);
        view.post(new en7(eo7Var, (byte) 2));
        return mbg.b;
    }
}
