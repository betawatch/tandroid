// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im6 b;

    public /* synthetic */ aj6(im6 im6Var, byte b) {
        this.a = b;
        this.b = im6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        im6 im6Var = this.b;
        switch (b) {
            case 0:
                im6Var.d0 = false;
                break;
            case 1:
                im6Var.y0 = false;
                im6Var.N1(true, true);
                break;
            default:
                if (im6Var.getParentActivity() != null && !im6Var.getParentActivity().isFinishing() && im6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
                    String M0 = fg6.M0(2131745743, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131745622, null);
                    alertDialog$Builder.j(fg6.M0(2131747506, null), new cj6(im6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
