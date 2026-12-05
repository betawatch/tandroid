// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rma implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bqa b;
    public final /* synthetic */ hvb c;
    public final /* synthetic */ e97 d;
    public final /* synthetic */ int e;

    public /* synthetic */ rma(bqa bqaVar, hvb hvbVar, int i, e97 e97Var) {
        this.b = bqaVar;
        this.c = hvbVar;
        this.e = i;
        this.d = e97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qd[] qdVarArr = {new qd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = kea.B(i).v0(this.d, null, new vi0(qdVarArr, (byte) 10));
                if (v0 != 0) {
                    pl.f3(new vma(qdVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                bqa bqaVar = this.b;
                Context context = bqaVar.getContext();
                hvb hvbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
                qd qdVar = alertDialog$Builder.a;
                qdVar.Q0 = false;
                e97 e97Var = this.d;
                if (e97Var.c4()) {
                    qdVar.S = ag6.M0(2131744422, null);
                    qdVar.U = ag6.M0(2131744423, null);
                } else {
                    qdVar.S = ag6.M0(2131744427, null);
                    qdVar.U = ag6.M0(2131744428, null);
                }
                alertDialog$Builder.j(ag6.M0(2131744439, null), new nn(bqaVar, hvbVar, e97Var, this.e, (byte) 10));
                xq8.y(null, 2131752562, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ rma(bqa bqaVar, hvb hvbVar, e97 e97Var, int i) {
        this.b = bqaVar;
        this.c = hvbVar;
        this.d = e97Var;
        this.e = i;
    }
}
