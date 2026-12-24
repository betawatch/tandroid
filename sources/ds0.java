// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls0 b;

    public /* synthetic */ ds0(ls0 ls0Var, byte b) {
        this.a = b;
        this.b = ls0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ls0 ls0Var = this.b;
        switch (b) {
            case 0:
                lra lraVar = ls0Var.G;
                lhb lhbVar = ls0Var.a;
                lraVar.a(lhbVar == null ? "" : lhbVar.E);
                break;
            default:
                ls0Var.G.b(ls0Var.a.E);
                break;
        }
    }
}
