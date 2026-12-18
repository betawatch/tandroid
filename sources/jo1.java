// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ ep7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ jo1(zw1 zw1Var, ep7 ep7Var, CharSequence charSequence, boolean z) {
        this.b = zw1Var;
        this.c = ep7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.F9(this.d, this.c, this.e);
                break;
            default:
                zw1 zw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var.Ka, zw1Var.getParentActivity());
                String M0 = on6.M0(R.string.AppName, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                String M02 = on6.M0(2131747437, null);
                ep7 ep7Var = this.c;
                alertDialog$Builder.j(M02, new vg((e) zw1Var, (r18) ep7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                eeVar.X = on6.M0(2131745289, null);
                zw1Var.showDialog(eeVar);
                ep7Var.E2 = 0;
                ep7.e1().edit().putInt("secretWebpage2", ep7Var.E2).commit();
                break;
        }
    }

    public /* synthetic */ jo1(zw1 zw1Var, CharSequence charSequence, ep7 ep7Var, boolean z) {
        this.b = zw1Var;
        this.d = charSequence;
        this.c = ep7Var;
        this.e = z;
    }
}
