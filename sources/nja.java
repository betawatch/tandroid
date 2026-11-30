// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nja implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yma b;
    public final /* synthetic */ trb c;
    public final /* synthetic */ a77 d;
    public final /* synthetic */ int e;

    public /* synthetic */ nja(yma ymaVar, trb trbVar, int i, a77 a77Var) {
        this.b = ymaVar;
        this.c = trbVar;
        this.e = i;
        this.d = a77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                id[] idVarArr = {new id(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = kba.B(i).v0(this.d, null, new xh0(idVarArr, (byte) 10));
                if (v0 != 0) {
                    hl.e3(new rja(idVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                yma ymaVar = this.b;
                Context context = ymaVar.getContext();
                trb trbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
                id idVar = alertDialog$Builder.a;
                idVar.Q0 = false;
                a77 a77Var = this.d;
                if (a77Var.b4()) {
                    idVar.S = xd6.M0(2131744473, null);
                    idVar.U = xd6.M0(2131744474, null);
                } else {
                    idVar.S = xd6.M0(2131744478, null);
                    idVar.U = xd6.M0(2131744479, null);
                }
                alertDialog$Builder.j(xd6.M0(2131744490, null), new an(ymaVar, trbVar, a77Var, this.e, (byte) 10));
                tn8.y(null, 2131752562, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ nja(yma ymaVar, trb trbVar, a77 a77Var, int i) {
        this.b = ymaVar;
        this.c = trbVar;
        this.d = a77Var;
        this.e = i;
    }
}
