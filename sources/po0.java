// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                es7.f(ygc.t0).k(es7.W2, yo0Var.S1, Boolean.TRUE);
                break;
            case 2:
                es7.f(ygc.t0).k(es7.W2, yo0Var.S1, Boolean.FALSE);
                break;
            case 3:
                qq8 qq8Var = new qq8(yo0Var.n1, yo0Var.a, null, yo0Var.H0);
                qq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: so0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        yo0 yo0Var2 = yo0Var;
                        switch (b4) {
                            case 0:
                                gj5 gj5Var = yo0Var2.X1.r;
                                if (gj5Var != null) {
                                    gj5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                gj5 gj5Var2 = yo0Var2.X1.r;
                                if (gj5Var2 != null) {
                                    gj5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                qq8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: to0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        yo0 yo0Var2 = yo0Var;
                        switch (b4) {
                            case 0:
                                gj5 gj5Var = yo0Var2.X1.r;
                                if (gj5Var != null) {
                                    gj5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                gj5 gj5Var2 = yo0Var2.X1.r;
                                if (gj5Var2 != null) {
                                    gj5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                qq8Var.show();
                break;
            default:
                qq8 qq8Var2 = new qq8(yo0Var.n1, yo0Var.a, null, yo0Var.H0);
                qq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: so0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        yo0 yo0Var2 = yo0Var;
                        switch (b4) {
                            case 0:
                                gj5 gj5Var = yo0Var2.X1.r;
                                if (gj5Var != null) {
                                    gj5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                gj5 gj5Var2 = yo0Var2.X1.r;
                                if (gj5Var2 != null) {
                                    gj5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                qq8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: to0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        yo0 yo0Var2 = yo0Var;
                        switch (b4) {
                            case 0:
                                gj5 gj5Var = yo0Var2.X1.r;
                                if (gj5Var != null) {
                                    gj5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                gj5 gj5Var2 = yo0Var2.X1.r;
                                if (gj5Var2 != null) {
                                    gj5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                qq8Var2.show();
                break;
        }
    }
}
