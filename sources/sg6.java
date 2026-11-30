// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak6 b;

    public /* synthetic */ sg6(ak6 ak6Var, byte b) {
        this.a = b;
        this.b = ak6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                ak6Var.d0 = false;
                break;
            case 1:
                ak6Var.y0 = false;
                ak6Var.M1(true, true);
                break;
            default:
                if (ak6Var.getParentActivity() != null && !ak6Var.getParentActivity().isFinishing() && ak6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
                    String M0 = xd6.M0(2131745790, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = xd6.M0(2131745669, null);
                    alertDialog$Builder.j(xd6.M0(2131747550, null), new ug6(ak6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
