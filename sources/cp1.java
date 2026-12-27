// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ kq7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ cp1(rx1 rx1Var, kq7 kq7Var, CharSequence charSequence, boolean z) {
        this.b = rx1Var;
        this.c = kq7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.M9(this.d, this.c, this.e);
                break;
            default:
                rx1 rx1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var.Na, rx1Var.getParentActivity());
                String M0 = qo6.M0(R.string.AppName, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                String M02 = qo6.M0(2131747396, null);
                kq7 kq7Var = this.c;
                alertDialog$Builder.j(M02, new uh((e) rx1Var, (a38) kq7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                dfVar.X = qo6.M0(2131745247, null);
                rx1Var.showDialog(dfVar);
                kq7Var.E2 = 0;
                kq7.g1().edit().putInt("secretWebpage2", kq7Var.E2).commit();
                break;
        }
    }

    public /* synthetic */ cp1(rx1 rx1Var, CharSequence charSequence, kq7 kq7Var, boolean z) {
        this.b = rx1Var;
        this.d = charSequence;
        this.c = kq7Var;
        this.e = z;
    }
}
