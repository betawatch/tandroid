// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl6 b;

    public /* synthetic */ li6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                tl6Var.d0 = false;
                break;
            case 1:
                tl6Var.y0 = false;
                tl6Var.N1(true, true);
                break;
            default:
                if (tl6Var.getParentActivity() != null && !tl6Var.getParentActivity().isFinishing() && tl6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                    String M0 = qf6.M0(2131745783, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = qf6.M0(2131745662, null);
                    alertDialog$Builder.j(qf6.M0(2131747545, null), new ni6(tl6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
