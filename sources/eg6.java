// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj6 b;

    public /* synthetic */ eg6(pj6 pj6Var, byte b) {
        this.a = b;
        this.b = pj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                pj6Var.g0 = false;
                break;
            case 1:
                pj6Var.E0 = false;
                pj6Var.e2(true, true);
                break;
            case 2:
                if (pj6Var.getParentActivity() != null && !pj6Var.getParentActivity().isFinishing() && pj6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                    String M0 = md6.M0(2131745599, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = md6.M0(2131745478, null);
                    alertDialog$Builder.j(md6.M0(2131747363, null), new ig6(pj6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
            default:
                pj6Var.finishFragment();
                break;
        }
    }
}
