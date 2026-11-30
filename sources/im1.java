// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ ef7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ im1(cv1 cv1Var, ef7 ef7Var, CharSequence charSequence, boolean z) {
        this.b = cv1Var;
        this.c = ef7Var;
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
                cv1 cv1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.Da, cv1Var.getParentActivity());
                String M0 = xd6.M0(R.string.AppName, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                String M02 = xd6.M0(2131747550, null);
                ef7 ef7Var = this.c;
                alertDialog$Builder.j(M02, new ag((e) cv1Var, (hq7) ef7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                idVar.U = xd6.M0(2131745405, null);
                cv1Var.showDialog(idVar);
                ef7Var.z2 = 0;
                ef7.e1().edit().putInt("secretWebpage2", ef7Var.z2).commit();
                break;
        }
    }

    public /* synthetic */ im1(cv1 cv1Var, CharSequence charSequence, ef7 ef7Var, boolean z) {
        this.b = cv1Var;
        this.d = charSequence;
        this.c = ef7Var;
        this.e = z;
    }
}
