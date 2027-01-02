// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn2 implements vjf, wjf, vu7, yf7 {
    public final /* synthetic */ kn2 a;

    public /* synthetic */ hn2(kn2 kn2Var) {
        this.a = kn2Var;
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(zefVar, view));
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((zef) obj);
    }

    @Override // yf7
    public final void o(boolean z) {
        kn2 kn2Var = this.a;
        kn2Var.finishFragment();
        kn2Var.getNotificationCenter().k(jq7.L2, Long.valueOf(-kn2Var.c), null, kn2Var.M, Boolean.valueOf(z));
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        wr5 f = mbgVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return mbg.b;
    }
}
