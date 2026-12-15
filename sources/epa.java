// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class epa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ rsa b;
    public final /* synthetic */ ayb c;
    public final /* synthetic */ bb7 d;
    public final /* synthetic */ int e;

    public /* synthetic */ epa(rsa rsaVar, ayb aybVar, int i, bb7 bb7Var) {
        this.b = rsaVar;
        this.c = aybVar;
        this.e = i;
        this.d = bb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                de[] deVarArr = {new de(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = rga.B(i).v0(this.d, null, new gj0(deVarArr, (byte) 10));
                if (v0 != 0) {
                    bm.g3(new jpa(deVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                rsa rsaVar = this.b;
                Context context = rsaVar.getContext();
                ayb aybVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                bb7 bb7Var = this.d;
                if (bb7Var.d4()) {
                    deVar.S = ii6.M0(2131744384, null);
                    deVar.U = ii6.M0(2131744385, null);
                } else {
                    deVar.S = ii6.M0(2131744389, null);
                    deVar.U = ii6.M0(2131744390, null);
                }
                alertDialog$Builder.j(ii6.M0(2131744401, null), new ao(rsaVar, aybVar, bb7Var, this.e, (byte) 10));
                dt8.z(null, 2131752564, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ epa(rsa rsaVar, ayb aybVar, bb7 bb7Var, int i) {
        this.b = rsaVar;
        this.c = aybVar;
        this.d = bb7Var;
        this.e = i;
    }
}
