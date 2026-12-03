// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ ah7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ in1(cw1 cw1Var, ah7 ah7Var, CharSequence charSequence, boolean z) {
        this.b = cw1Var;
        this.c = ah7Var;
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
                cw1 cw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var.Da, cw1Var.getParentActivity());
                String M0 = qf6.M0(R.string.AppName, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                String M02 = qf6.M0(2131747545, null);
                ah7 ah7Var = this.c;
                alertDialog$Builder.j(M02, new ig((e) cw1Var, (as7) ah7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                qdVar.U = qf6.M0(2131745397, null);
                cw1Var.showDialog(qdVar);
                ah7Var.B2 = 0;
                ah7.e1().edit().putInt("secretWebpage2", ah7Var.B2).commit();
                break;
        }
    }

    public /* synthetic */ in1(cw1 cw1Var, CharSequence charSequence, ah7 ah7Var, boolean z) {
        this.b = cw1Var;
        this.d = charSequence;
        this.c = ah7Var;
        this.e = z;
    }
}
