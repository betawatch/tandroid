// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ mj7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ pn1(gw1 gw1Var, mj7 mj7Var, CharSequence charSequence, boolean z) {
        this.b = gw1Var;
        this.c = mj7Var;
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
                String M0 = ii6.M0(R.string.AppName, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                String M02 = ii6.M0(2131747473, null);
                mj7 mj7Var = this.c;
                alertDialog$Builder.j(M02, new ug((e) gw1Var, (ov7) mj7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                deVar.U = ii6.M0(2131745325, null);
                gw1Var.showDialog(deVar);
                mj7Var.B2 = 0;
                mj7.e1().edit().putInt("secretWebpage2", mj7Var.B2).commit();
                break;
        }
    }

    public /* synthetic */ pn1(gw1 gw1Var, CharSequence charSequence, mj7 mj7Var, boolean z) {
        this.b = gw1Var;
        this.d = charSequence;
        this.c = mj7Var;
        this.e = z;
    }
}
