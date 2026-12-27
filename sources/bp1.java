// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ wp7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ bp1(qx1 qx1Var, wp7 wp7Var, CharSequence charSequence, boolean z) {
        this.b = qx1Var;
        this.c = wp7Var;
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
                qx1 qx1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qx1Var.Na, qx1Var.getParentActivity());
                String M0 = oo6.M0(R.string.AppName, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                String M02 = oo6.M0(2131747396, null);
                wp7 wp7Var = this.c;
                alertDialog$Builder.j(M02, new uh((e) qx1Var, (m28) wp7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                dfVar.X = oo6.M0(2131745247, null);
                qx1Var.showDialog(dfVar);
                wp7Var.E2 = 0;
                wp7.g1().edit().putInt("secretWebpage2", wp7Var.E2).commit();
                break;
        }
    }

    public /* synthetic */ bp1(qx1 qx1Var, CharSequence charSequence, wp7 wp7Var, boolean z) {
        this.b = qx1Var;
        this.d = charSequence;
        this.c = wp7Var;
        this.e = z;
    }
}
