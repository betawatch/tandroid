// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tka implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ foa b;
    public final /* synthetic */ atb c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ int e;

    public /* synthetic */ tka(foa foaVar, atb atbVar, int i, z77 z77Var) {
        this.b = foaVar;
        this.c = atbVar;
        this.e = i;
        this.d = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hd[] hdVarArr = {new hd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = oca.B(i).v0(this.d, null, new hi0(hdVarArr, (byte) 10));
                if (v0 != 0) {
                    gl.e3(new xka(hdVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                foa foaVar = this.b;
                Context context = foaVar.getContext();
                atb atbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q0 = false;
                z77 z77Var = this.d;
                if (z77Var.b4()) {
                    hdVar.S = ue6.M0(2131744471, null);
                    hdVar.U = ue6.M0(2131744472, null);
                } else {
                    hdVar.S = ue6.M0(2131744476, null);
                    hdVar.U = ue6.M0(2131744477, null);
                }
                alertDialog$Builder.j(ue6.M0(2131744488, null), new zm(foaVar, atbVar, z77Var, this.e, (byte) 10));
                zo8.y(null, 2131752562, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ tka(foa foaVar, atb atbVar, z77 z77Var, int i) {
        this.b = foaVar;
        this.c = atbVar;
        this.d = z77Var;
        this.e = i;
    }
}
