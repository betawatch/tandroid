// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class apa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ nsa b;
    public final /* synthetic */ rxb c;
    public final /* synthetic */ xa7 d;
    public final /* synthetic */ int e;

    public /* synthetic */ apa(nsa nsaVar, rxb rxbVar, int i, xa7 xa7Var) {
        this.b = nsaVar;
        this.c = rxbVar;
        this.e = i;
        this.d = xa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                de[] deVarArr = {new de(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = nga.B(i).v0(this.d, null, new gj0(deVarArr, (byte) 10));
                if (v0 != 0) {
                    bm.g3(new fpa(deVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                nsa nsaVar = this.b;
                Context context = nsaVar.getContext();
                rxb rxbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                xa7 xa7Var = this.d;
                if (xa7Var.d4()) {
                    deVar.S = fi6.M0(2131744384, null);
                    deVar.U = fi6.M0(2131744385, null);
                } else {
                    deVar.S = fi6.M0(2131744389, null);
                    deVar.U = fi6.M0(2131744390, null);
                }
                alertDialog$Builder.j(fi6.M0(2131744401, null), new ao(nsaVar, rxbVar, xa7Var, this.e, (byte) 10));
                zs8.z(null, 2131752564, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ apa(nsa nsaVar, rxb rxbVar, xa7 xa7Var, int i) {
        this.b = nsaVar;
        this.c = rxbVar;
        this.d = xa7Var;
        this.e = i;
    }
}
