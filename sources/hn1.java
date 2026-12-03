// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ yg7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ hn1(bw1 bw1Var, yg7 yg7Var, CharSequence charSequence, boolean z) {
        this.b = bw1Var;
        this.c = yg7Var;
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
                bw1 bw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.Da, bw1Var.getParentActivity());
                String M0 = of6.M0(R.string.AppName, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                String M02 = of6.M0(2131747545, null);
                yg7 yg7Var = this.c;
                alertDialog$Builder.j(M02, new hg((e) bw1Var, (zr7) yg7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                pdVar.U = of6.M0(2131745400, null);
                bw1Var.showDialog(pdVar);
                yg7Var.z2 = 0;
                yg7.e1().edit().putInt("secretWebpage2", yg7Var.z2).commit();
                break;
        }
    }

    public /* synthetic */ hn1(bw1 bw1Var, CharSequence charSequence, yg7 yg7Var, boolean z) {
        this.b = bw1Var;
        this.d = charSequence;
        this.c = yg7Var;
        this.e = z;
    }
}
