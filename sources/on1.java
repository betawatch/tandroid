// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class on1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ qh7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ on1(gw1 gw1Var, qh7 qh7Var, CharSequence charSequence, boolean z) {
        this.b = gw1Var;
        this.c = qh7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.B9(this.d, this.c, this.e);
                break;
            default:
                gw1 gw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Da, gw1Var.getParentActivity());
                String M0 = fg6.M0(R.string.AppName, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                String M02 = fg6.M0(2131747506, null);
                qh7 qh7Var = this.c;
                alertDialog$Builder.j(M02, new og((e) gw1Var, (ut7) qh7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                wdVar.U = fg6.M0(2131745358, null);
                gw1Var.showDialog(wdVar);
                qh7Var.B2 = 0;
                qh7.e1().edit().putInt("secretWebpage2", qh7Var.B2).commit();
                break;
        }
    }

    public /* synthetic */ on1(gw1 gw1Var, CharSequence charSequence, qh7 qh7Var, boolean z) {
        this.b = gw1Var;
        this.d = charSequence;
        this.c = qh7Var;
        this.e = z;
    }
}
