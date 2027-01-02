// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns0 b;

    public /* synthetic */ gs0(ns0 ns0Var, byte b) {
        this.a = b;
        this.b = ns0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ns0 ns0Var = this.b;
        switch (b) {
            case 0:
                bfa bfaVar = ns0Var.J;
                a3b a3bVar = ns0Var.a;
                bfaVar.a(a3bVar == null ? "" : a3bVar.E);
                break;
            default:
                ns0Var.J.b(ns0Var.a.E);
                break;
        }
    }
}
