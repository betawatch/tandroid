// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dpa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qsa b;
    public final /* synthetic */ yxb c;
    public final /* synthetic */ ab7 d;
    public final /* synthetic */ int e;

    public /* synthetic */ dpa(qsa qsaVar, yxb yxbVar, int i, ab7 ab7Var) {
        this.b = qsaVar;
        this.c = yxbVar;
        this.e = i;
        this.d = ab7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                de[] deVarArr = {new de(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = qga.B(i).v0(this.d, null, new gj0(deVarArr, (byte) 10));
                if (v0 != 0) {
                    bm.g3(new ipa(deVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                qsa qsaVar = this.b;
                Context context = qsaVar.getContext();
                yxb yxbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                ab7 ab7Var = this.d;
                if (ab7Var.d4()) {
                    deVar.S = hi6.M0(2131744384, null);
                    deVar.U = hi6.M0(2131744385, null);
                } else {
                    deVar.S = hi6.M0(2131744389, null);
                    deVar.U = hi6.M0(2131744390, null);
                }
                alertDialog$Builder.j(hi6.M0(2131744401, null), new ao(qsaVar, yxbVar, ab7Var, this.e, (byte) 10));
                ct8.z(null, 2131752564, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ dpa(qsa qsaVar, yxb yxbVar, ab7 ab7Var, int i) {
        this.b = qsaVar;
        this.c = yxbVar;
        this.d = ab7Var;
        this.e = i;
    }
}
