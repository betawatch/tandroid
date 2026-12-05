// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ kh7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ in1(bw1 bw1Var, kh7 kh7Var, CharSequence charSequence, boolean z) {
        this.b = bw1Var;
        this.c = kh7Var;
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
                String M0 = ag6.M0(R.string.AppName, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                String M02 = ag6.M0(2131747505, null);
                kh7 kh7Var = this.c;
                alertDialog$Builder.j(M02, new ig((e) bw1Var, (nt7) kh7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                qdVar.U = ag6.M0(2131745357, null);
                bw1Var.showDialog(qdVar);
                kh7Var.B2 = 0;
                kh7.e1().edit().putInt("secretWebpage2", kh7Var.B2).commit();
                break;
        }
    }

    public /* synthetic */ in1(bw1 bw1Var, CharSequence charSequence, kh7 kh7Var, boolean z) {
        this.b = bw1Var;
        this.d = charSequence;
        this.c = kh7Var;
        this.e = z;
    }
}
