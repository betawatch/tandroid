// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ fg7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ um1(ov1 ov1Var, fg7 fg7Var, CharSequence charSequence, boolean z) {
        this.b = ov1Var;
        this.c = fg7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.A9(this.d, this.c, this.e);
                break;
            default:
                ov1 ov1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var.Da, ov1Var.getParentActivity());
                String M0 = ve6.M0(R.string.AppName, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                String M02 = ve6.M0(2131747550, null);
                fg7 fg7Var = this.c;
                alertDialog$Builder.j(M02, new zf((e) ov1Var, (jr7) fg7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                hdVar.U = ve6.M0(2131745405, null);
                ov1Var.showDialog(hdVar);
                fg7Var.z2 = 0;
                fg7.e1().edit().putInt("secretWebpage2", fg7Var.z2).commit();
                break;
        }
    }

    public /* synthetic */ um1(ov1 ov1Var, CharSequence charSequence, fg7 fg7Var, boolean z) {
        this.b = ov1Var;
        this.d = charSequence;
        this.c = fg7Var;
        this.e = z;
    }
}
