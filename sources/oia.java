// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oia implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zla b;
    public final /* synthetic */ wqb c;
    public final /* synthetic */ s67 d;
    public final /* synthetic */ int e;

    public /* synthetic */ oia(zla zlaVar, wqb wqbVar, int i, s67 s67Var) {
        this.b = zlaVar;
        this.c = wqbVar;
        this.e = i;
        this.d = s67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ie[] ieVarArr = {new ie(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = jaa.B(i).v0(this.d, null, new xi0(ieVarArr, (byte) 10));
                if (v0 != 0) {
                    hm.d3(new sia(ieVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                zla zlaVar = this.b;
                Context context = zlaVar.getContext();
                wqb wqbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                ie ieVar = alertDialog$Builder.a;
                ieVar.Q0 = false;
                s67 s67Var = this.d;
                if (s67Var.b4()) {
                    ieVar.S = nd6.M0(2131744449, null);
                    ieVar.U = nd6.M0(2131744450, null);
                } else {
                    ieVar.S = nd6.M0(2131744454, null);
                    ieVar.U = nd6.M0(2131744455, null);
                }
                alertDialog$Builder.j(nd6.M0(2131744466, null), new ao(zlaVar, wqbVar, s67Var, this.e, (byte) 10));
                um8.y(null, 2131752538, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ oia(zla zlaVar, wqb wqbVar, s67 s67Var, int i) {
        this.b = zlaVar;
        this.c = wqbVar;
        this.d = s67Var;
        this.e = i;
    }
}
