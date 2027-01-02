// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo0 implements te, vu7, k15 {
    public final /* synthetic */ ny0 a;

    public /* synthetic */ jo0(ny0 ny0Var) {
        this.a = ny0Var;
    }

    @Override // k15
    public final int j() {
        return eve.u0(eve.b5, this.a.K0);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        this.a.dismiss();
        mz4.c1(false, null);
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        return this.a.V(mbgVar);
    }
}
