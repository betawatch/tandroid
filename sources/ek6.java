// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn6 b;

    public /* synthetic */ ek6(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                nn6Var.d0 = false;
                break;
            case 1:
                nn6Var.A0 = false;
                nn6Var.P1(true, true);
                break;
            default:
                if (nn6Var.getParentActivity() != null && !nn6Var.getParentActivity().isFinishing() && nn6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
                    String M0 = jh6.M0(2131745726, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = jh6.M0(2131745605, null);
                    alertDialog$Builder.j(jh6.M0(2131747489, null), new gk6(nn6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
