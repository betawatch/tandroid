// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cna implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ oqa b;
    public final /* synthetic */ nvb c;
    public final /* synthetic */ k97 d;
    public final /* synthetic */ int e;

    public /* synthetic */ cna(oqa oqaVar, nvb nvbVar, int i, k97 k97Var) {
        this.b = oqaVar;
        this.c = nvbVar;
        this.e = i;
        this.d = k97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wd[] wdVarArr = {new wd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = vea.B(i).v0(this.d, null, new aj0(wdVarArr, (byte) 10));
                if (v0 != 0) {
                    ul.f3(new ina(wdVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                oqa oqaVar = this.b;
                Context context = oqaVar.getContext();
                nvb nvbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                wd wdVar = alertDialog$Builder.a;
                wdVar.N0 = false;
                k97 k97Var = this.d;
                if (k97Var.c4()) {
                    wdVar.S = fg6.M0(2131744423, null);
                    wdVar.U = fg6.M0(2131744424, null);
                } else {
                    wdVar.S = fg6.M0(2131744428, null);
                    wdVar.U = fg6.M0(2131744429, null);
                }
                alertDialog$Builder.j(fg6.M0(2131744440, null), new sn(oqaVar, nvbVar, k97Var, this.e, (byte) 10));
                er8.y(null, 2131752563, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ cna(oqa oqaVar, nvb nvbVar, k97 k97Var, int i) {
        this.b = oqaVar;
        this.c = nvbVar;
        this.d = k97Var;
        this.e = i;
    }
}
