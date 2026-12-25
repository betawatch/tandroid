// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ cq7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ gp1(wx1 wx1Var, cq7 cq7Var, CharSequence charSequence, boolean z) {
        this.b = wx1Var;
        this.c = cq7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.J9(this.d, this.c, this.e);
                break;
            default:
                wx1 wx1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var.Ma, wx1Var.getParentActivity());
                String M0 = uo6.M0(R.string.AppName, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                String M02 = uo6.M0(2131747396, null);
                cq7 cq7Var = this.c;
                alertDialog$Builder.j(M02, new vh((e) wx1Var, (r28) cq7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                efVar.X = uo6.M0(2131745247, null);
                wx1Var.showDialog(efVar);
                cq7Var.E2 = 0;
                cq7.g1().edit().putInt("secretWebpage2", cq7Var.E2).commit();
                break;
        }
    }

    public /* synthetic */ gp1(wx1 wx1Var, CharSequence charSequence, cq7 cq7Var, boolean z) {
        this.b = wx1Var;
        this.d = charSequence;
        this.c = cq7Var;
        this.e = z;
    }
}
