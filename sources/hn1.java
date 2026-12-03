// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ zg7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ hn1(bw1 bw1Var, zg7 zg7Var, CharSequence charSequence, boolean z) {
        this.b = bw1Var;
        this.c = zg7Var;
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
                String M0 = pf6.M0(R.string.AppName, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                String M02 = pf6.M0(2131747545, null);
                zg7 zg7Var = this.c;
                alertDialog$Builder.j(M02, new hg((e) bw1Var, (as7) zg7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                pdVar.U = pf6.M0(2131745400, null);
                bw1Var.showDialog(pdVar);
                zg7Var.z2 = 0;
                zg7.e1().edit().putInt("secretWebpage2", zg7Var.z2).commit();
                break;
        }
    }

    public /* synthetic */ hn1(bw1 bw1Var, CharSequence charSequence, zg7 zg7Var, boolean z) {
        this.b = bw1Var;
        this.d = charSequence;
        this.c = zg7Var;
        this.e = z;
    }
}
