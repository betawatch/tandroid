// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jla implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ uoa b;
    public final /* synthetic */ stb c;
    public final /* synthetic */ t87 d;
    public final /* synthetic */ int e;

    public /* synthetic */ jla(uoa uoaVar, stb stbVar, int i, t87 t87Var) {
        this.b = uoaVar;
        this.c = stbVar;
        this.e = i;
        this.d = t87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pd[] pdVarArr = {new pd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = dda.B(i).v0(this.d, null, new ui0(pdVarArr, (byte) 10));
                if (v0 != 0) {
                    ol.e3(new mla(pdVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                uoa uoaVar = this.b;
                Context context = uoaVar.getContext();
                stb stbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                pd pdVar = alertDialog$Builder.a;
                pdVar.Q0 = false;
                t87 t87Var = this.d;
                if (t87Var.b4()) {
                    pdVar.S = pf6.M0(2131744467, null);
                    pdVar.U = pf6.M0(2131744468, null);
                } else {
                    pdVar.S = pf6.M0(2131744472, null);
                    pdVar.U = pf6.M0(2131744473, null);
                }
                alertDialog$Builder.j(pf6.M0(2131744484, null), new mn(uoaVar, stbVar, t87Var, this.e, (byte) 10));
                op8.y(null, 2131752562, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ jla(uoa uoaVar, stb stbVar, t87 t87Var, int i) {
        this.b = uoaVar;
        this.c = stbVar;
        this.d = t87Var;
        this.e = i;
    }
}
