// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ska implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ eoa b;
    public final /* synthetic */ ysb c;
    public final /* synthetic */ a87 d;
    public final /* synthetic */ int e;

    public /* synthetic */ ska(eoa eoaVar, ysb ysbVar, int i, a87 a87Var) {
        this.b = eoaVar;
        this.c = ysbVar;
        this.e = i;
        this.d = a87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hd[] hdVarArr = {new hd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = nca.B(i).v0(this.d, null, new hi0(hdVarArr, (byte) 10));
                if (v0 != 0) {
                    gl.e3(new wka(hdVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                eoa eoaVar = this.b;
                Context context = eoaVar.getContext();
                ysb ysbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q0 = false;
                a87 a87Var = this.d;
                if (a87Var.b4()) {
                    hdVar.S = ve6.M0(2131744473, null);
                    hdVar.U = ve6.M0(2131744474, null);
                } else {
                    hdVar.S = ve6.M0(2131744478, null);
                    hdVar.U = ve6.M0(2131744479, null);
                }
                alertDialog$Builder.j(ve6.M0(2131744490, null), new zm(eoaVar, ysbVar, a87Var, this.e, (byte) 10));
                yo8.y(null, 2131752562, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ ska(eoa eoaVar, ysb ysbVar, a87 a87Var, int i) {
        this.b = eoaVar;
        this.c = ysbVar;
        this.d = a87Var;
        this.e = i;
    }
}
