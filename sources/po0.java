// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo0 b;

    public /* synthetic */ po0(yo0 yo0Var, byte b) {
        this.a = b;
        this.b = yo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final yo0 yo0Var = this.b;
        switch (b) {
            case 0:
                pl.v1(yo0Var.j1);
                break;
            case 1:
                rt7.f(nic.t0).k(rt7.Y2, yo0Var.S1, Boolean.TRUE);
                break;
            case 2:
                rt7.f(nic.t0).k(rt7.Y2, yo0Var.S1, Boolean.FALSE);
                break;
            case 3:
                zr8 zr8Var = new zr8(yo0Var.n1, yo0Var.a, null, yo0Var.H0);
                zr8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: so0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        yo0 yo0Var2 = yo0Var;
                        switch (b4) {
                            case 0:
                                oj5 oj5Var = yo0Var2.X1.r;
                                if (oj5Var != null) {
                                    oj5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                oj5 oj5Var2 = yo0Var2.X1.r;
                                if (oj5Var2 != null) {
                                    oj5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                zr8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: to0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        yo0 yo0Var2 = yo0Var;
                        switch (b4) {
                            case 0:
                                oj5 oj5Var = yo0Var2.X1.r;
                                if (oj5Var != null) {
                                    oj5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                oj5 oj5Var2 = yo0Var2.X1.r;
                                if (oj5Var2 != null) {
                                    oj5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                zr8Var.show();
                break;
            default:
                zr8 zr8Var2 = new zr8(yo0Var.n1, yo0Var.a, null, yo0Var.H0);
                zr8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: so0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        yo0 yo0Var2 = yo0Var;
                        switch (b4) {
                            case 0:
                                oj5 oj5Var = yo0Var2.X1.r;
                                if (oj5Var != null) {
                                    oj5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                oj5 oj5Var2 = yo0Var2.X1.r;
                                if (oj5Var2 != null) {
                                    oj5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                zr8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: to0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        yo0 yo0Var2 = yo0Var;
                        switch (b4) {
                            case 0:
                                oj5 oj5Var = yo0Var2.X1.r;
                                if (oj5Var != null) {
                                    oj5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                oj5 oj5Var2 = yo0Var2.X1.r;
                                if (oj5Var2 != null) {
                                    oj5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                zr8Var2.show();
                break;
        }
    }
}
