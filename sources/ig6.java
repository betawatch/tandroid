// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj6 b;

    public /* synthetic */ ig6(rj6 rj6Var, byte b) {
        this.a = b;
        this.b = rj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rj6 rj6Var = this.b;
        switch (b) {
            case 0:
                rj6Var.d0 = false;
                break;
            case 1:
                rj6Var.y0 = false;
                rj6Var.N1(true, true);
                break;
            default:
                if (rj6Var.getParentActivity() != null && !rj6Var.getParentActivity().isFinishing() && rj6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
                    String M0 = nd6.M0(2131745766, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131745645, null);
                    alertDialog$Builder.j(nd6.M0(2131747526, null), new kg6(rj6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
