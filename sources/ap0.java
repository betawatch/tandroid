// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                am.w1(jp0Var.j1);
                break;
            case 1:
                ru7.f(djc.t0).k(ru7.Y2, jp0Var.S1, Boolean.TRUE);
                break;
            case 2:
                ru7.f(djc.t0).k(ru7.Y2, jp0Var.S1, Boolean.FALSE);
                break;
            case 3:
                bt8 bt8Var = new bt8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                bt8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                xk5 xk5Var = jp0Var2.X1.r;
                                if (xk5Var != null) {
                                    xk5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                xk5 xk5Var2 = jp0Var2.X1.r;
                                if (xk5Var2 != null) {
                                    xk5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bt8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ep0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                xk5 xk5Var = jp0Var2.X1.r;
                                if (xk5Var != null) {
                                    xk5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                xk5 xk5Var2 = jp0Var2.X1.r;
                                if (xk5Var2 != null) {
                                    xk5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bt8Var.show();
                break;
            default:
                bt8 bt8Var2 = new bt8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                bt8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                xk5 xk5Var = jp0Var2.X1.r;
                                if (xk5Var != null) {
                                    xk5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                xk5 xk5Var2 = jp0Var2.X1.r;
                                if (xk5Var2 != null) {
                                    xk5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bt8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ep0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                xk5 xk5Var = jp0Var2.X1.r;
                                if (xk5Var != null) {
                                    xk5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                xk5 xk5Var2 = jp0Var2.X1.r;
                                if (xk5Var2 != null) {
                                    xk5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bt8Var2.show();
                break;
        }
    }
}
