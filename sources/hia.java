// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hia implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sla b;
    public final /* synthetic */ kqb c;
    public final /* synthetic */ y57 d;
    public final /* synthetic */ int e;

    public /* synthetic */ hia(sla slaVar, kqb kqbVar, int i, y57 y57Var) {
        this.b = slaVar;
        this.c = kqbVar;
        this.e = i;
        this.d = y57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hd[] hdVarArr = {new hd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = eaa.B(i).v0(this.d, null, new xh0(hdVarArr, (byte) 10));
                if (v0 != 0) {
                    gl.e3(new kia(hdVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                sla slaVar = this.b;
                Context context = slaVar.getContext();
                kqb kqbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q0 = false;
                y57 y57Var = this.d;
                if (y57Var.b4()) {
                    hdVar.S = sc6.M0(2131744473, null);
                    hdVar.U = sc6.M0(2131744474, null);
                } else {
                    hdVar.S = sc6.M0(2131744478, null);
                    hdVar.U = sc6.M0(2131744479, null);
                }
                alertDialog$Builder.j(sc6.M0(2131744490, null), new zm(slaVar, kqbVar, y57Var, this.e, (byte) 10));
                km8.y(null, 2131752562, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ hia(sla slaVar, kqb kqbVar, y57 y57Var, int i) {
        this.b = slaVar;
        this.c = kqbVar;
        this.d = y57Var;
        this.e = i;
    }
}
