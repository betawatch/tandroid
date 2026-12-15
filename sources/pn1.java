// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ oj7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ pn1(gw1 gw1Var, oj7 oj7Var, CharSequence charSequence, boolean z) {
        this.b = gw1Var;
        this.c = oj7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.y9(this.d, this.c, this.e);
                break;
            default:
                gw1 gw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Ga, gw1Var.getParentActivity());
                String M0 = ki6.M0(R.string.AppName, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                String M02 = ki6.M0(2131747473, null);
                oj7 oj7Var = this.c;
                alertDialog$Builder.j(M02, new ug((e) gw1Var, (qv7) oj7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                deVar.U = ki6.M0(2131745325, null);
                gw1Var.showDialog(deVar);
                oj7Var.B2 = 0;
                oj7.e1().edit().putInt("secretWebpage2", oj7Var.B2).commit();
                break;
        }
    }

    public /* synthetic */ pn1(gw1 gw1Var, CharSequence charSequence, oj7 oj7Var, boolean z) {
        this.b = gw1Var;
        this.d = charSequence;
        this.c = oj7Var;
        this.e = z;
    }
}
