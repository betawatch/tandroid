// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ xi7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ tn1(kw1 kw1Var, xi7 xi7Var, CharSequence charSequence, boolean z) {
        this.b = kw1Var;
        this.c = xi7Var;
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
                kw1 kw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var.Da, kw1Var.getParentActivity());
                String M0 = kh6.M0(R.string.AppName, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                String M02 = kh6.M0(2131747497, null);
                xi7 xi7Var = this.c;
                alertDialog$Builder.j(M02, new ug((e) kw1Var, (zu7) xi7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                deVar.U = kh6.M0(2131745349, null);
                kw1Var.showDialog(deVar);
                xi7Var.B2 = 0;
                xi7.e1().edit().putInt("secretWebpage2", xi7Var.B2).commit();
                break;
        }
    }

    public /* synthetic */ tn1(kw1 kw1Var, CharSequence charSequence, xi7 xi7Var, boolean z) {
        this.b = kw1Var;
        this.d = charSequence;
        this.c = xi7Var;
        this.e = z;
    }
}
