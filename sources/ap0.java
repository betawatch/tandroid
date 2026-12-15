// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp0 b;

    public /* synthetic */ ap0(jp0 jp0Var, byte b) {
        this.a = b;
        this.b = jp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                bm.w1(jp0Var.j1);
                break;
            case 1:
                rv7.f(dlc.t0).k(rv7.Y2, jp0Var.S1, Boolean.TRUE);
                break;
            case 2:
                rv7.f(dlc.t0).k(rv7.Y2, jp0Var.S1, Boolean.FALSE);
                break;
            case 3:
                eu8 eu8Var = new eu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                eu8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                ul5 ul5Var = jp0Var2.X1.r;
                                if (ul5Var != null) {
                                    ul5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                ul5 ul5Var2 = jp0Var2.X1.r;
                                if (ul5Var2 != null) {
                                    ul5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                eu8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ep0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                ul5 ul5Var = jp0Var2.X1.r;
                                if (ul5Var != null) {
                                    ul5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                ul5 ul5Var2 = jp0Var2.X1.r;
                                if (ul5Var2 != null) {
                                    ul5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                eu8Var.show();
                break;
            default:
                eu8 eu8Var2 = new eu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                eu8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                ul5 ul5Var = jp0Var2.X1.r;
                                if (ul5Var != null) {
                                    ul5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                ul5 ul5Var2 = jp0Var2.X1.r;
                                if (ul5Var2 != null) {
                                    ul5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                eu8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ep0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                ul5 ul5Var = jp0Var2.X1.r;
                                if (ul5Var != null) {
                                    ul5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                ul5 ul5Var2 = jp0Var2.X1.r;
                                if (ul5Var2 != null) {
                                    ul5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                eu8Var2.show();
                break;
        }
    }
}
