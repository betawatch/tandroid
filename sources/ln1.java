// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ pk7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ ln1(zv1 zv1Var, pk7 pk7Var, CharSequence charSequence, boolean z) {
        this.b = zv1Var;
        this.c = pk7Var;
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
                zv1 zv1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ia, zv1Var.getParentActivity());
                String M0 = wi6.M0(R.string.AppName, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                String M02 = wi6.M0(2131747424, null);
                pk7 pk7Var = this.c;
                alertDialog$Builder.j(M02, new ug((e) zv1Var, (tw7) pk7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                deVar.U = wi6.M0(2131745275, null);
                zv1Var.showDialog(deVar);
                pk7Var.B2 = 0;
                pk7.e1().edit().putInt("secretWebpage2", pk7Var.B2).commit();
                break;
        }
    }

    public /* synthetic */ ln1(zv1 zv1Var, CharSequence charSequence, pk7 pk7Var, boolean z) {
        this.b = zv1Var;
        this.d = charSequence;
        this.c = pk7Var;
        this.e = z;
    }
}
