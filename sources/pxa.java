// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pxa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ t0b b;
    public final /* synthetic */ bqd c;
    public final /* synthetic */ hh7 d;
    public final /* synthetic */ int e;

    public /* synthetic */ pxa(t0b t0bVar, bqd bqdVar, int i, hh7 hh7Var) {
        this.b = t0bVar;
        this.c = bqdVar;
        this.e = i;
        this.d = hh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                df[] dfVarArr = {new df(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = xoa.B(i).v0(this.d, null, new pk0(dfVarArr, (byte) 10));
                if (v0 != 0) {
                    an.i3(new txa(dfVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                t0b t0bVar = this.b;
                Context context = t0bVar.getContext();
                bqd bqdVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
                df dfVar = alertDialog$Builder.a;
                dfVar.Q0 = false;
                hh7 hh7Var = this.d;
                if (hh7Var.n4()) {
                    dfVar.V = oo6.M0(2131744277, null);
                    dfVar.X = oo6.M0(2131744278, null);
                } else {
                    dfVar.V = oo6.M0(2131744282, null);
                    dfVar.X = oo6.M0(2131744283, null);
                }
                alertDialog$Builder.j(oo6.M0(2131744294, null), new ap(t0bVar, bqdVar, hh7Var, this.e, (byte) 10));
                g09.z(null, 2131752532, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ pxa(t0b t0bVar, bqd bqdVar, hh7 hh7Var, int i) {
        this.b = t0bVar;
        this.c = bqdVar;
        this.d = hh7Var;
        this.e = i;
    }
}
