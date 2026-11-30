// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ ce7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ im1(cv1 cv1Var, ce7 ce7Var, CharSequence charSequence, boolean z) {
        this.b = cv1Var;
        this.c = ce7Var;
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
                cv1 cv1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.Ca, cv1Var.getParentActivity());
                String M0 = sc6.M0(R.string.AppName, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                String M02 = sc6.M0(2131747550, null);
                ce7 ce7Var = this.c;
                alertDialog$Builder.j(M02, new zf((e) cv1Var, (ap7) ce7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                hdVar.U = sc6.M0(2131745405, null);
                cv1Var.showDialog(hdVar);
                ce7Var.z2 = 0;
                ce7.e1().edit().putInt("secretWebpage2", ce7Var.z2).commit();
                break;
        }
    }

    public /* synthetic */ im1(cv1 cv1Var, CharSequence charSequence, ce7 ce7Var, boolean z) {
        this.b = cv1Var;
        this.d = charSequence;
        this.c = ce7Var;
        this.e = z;
    }
}
