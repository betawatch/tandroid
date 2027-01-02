// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i68 implements vu7, te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d78 b;

    public /* synthetic */ i68(d78 d78Var, byte b) {
        this.a = b;
        this.b = d78Var;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        d78 d78Var = this.b;
        switch (b) {
            case 1:
                d78Var.finishFragment();
                break;
            default:
                d78Var.J0();
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        wr5 J0 = pm.J0(mbgVar, false);
        d78 d78Var = this.b;
        d78Var.f0 = J0;
        l30 l30Var = d78Var.h.b;
        int i = J0.a;
        int paddingTop = l30Var.getPaddingTop();
        wr5 wr5Var = d78Var.f0;
        l30Var.setPadding(i, paddingTop, wr5Var.c, pm.M(72.0f) + wr5Var.d);
        l30 l30Var2 = d78Var.n.b;
        int i2 = d78Var.f0.a;
        int paddingTop2 = l30Var2.getPaddingTop();
        wr5 wr5Var2 = d78Var.f0;
        l30Var2.setPadding(i2, paddingTop2, wr5Var2.c, pm.M(72.0f) + wr5Var2.d);
        FrameLayout frameLayout = d78Var.T;
        wr5 wr5Var3 = d78Var.f0;
        frameLayout.setPadding(wr5Var3.a, 0, wr5Var3.c, wr5Var3.d);
        return mbg.b;
    }
}
