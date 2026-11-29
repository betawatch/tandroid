// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ ye7 c;
    public final /* synthetic */ CharSequence d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ gn1(zv1 zv1Var, ye7 ye7Var, CharSequence charSequence, boolean z) {
        this.b = zv1Var;
        this.c = ye7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.C9(this.d, this.c, this.e);
                break;
            default:
                zv1 zv1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ca, zv1Var.getParentActivity());
                String M0 = nd6.M0(R.string.AppName, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                String M02 = nd6.M0(2131747526, null);
                ye7 ye7Var = this.c;
                alertDialog$Builder.j(M02, new ah((e) zv1Var, (kp7) ye7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                ieVar.U = nd6.M0(2131745381, null);
                zv1Var.showDialog(ieVar);
                ye7Var.z2 = 0;
                ye7.f1().edit().putInt("secretWebpage2", ye7Var.z2).commit();
                break;
        }
    }

    public /* synthetic */ gn1(zv1 zv1Var, CharSequence charSequence, ye7 ye7Var, boolean z) {
        this.b = zv1Var;
        this.d = charSequence;
        this.c = ye7Var;
        this.e = z;
    }
}
