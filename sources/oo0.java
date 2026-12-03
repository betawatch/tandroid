// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo0 b;

    public /* synthetic */ oo0(xo0 xo0Var, byte b) {
        this.a = b;
        this.b = xo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final xo0 xo0Var = this.b;
        switch (b) {
            case 0:
                ol.u1(xo0Var.j1);
                break;
            case 1:
                es7.f(ygc.t0).k(es7.W2, xo0Var.S1, Boolean.TRUE);
                break;
            case 2:
                es7.f(ygc.t0).k(es7.W2, xo0Var.S1, Boolean.FALSE);
                break;
            case 3:
                qq8 qq8Var = new qq8(xo0Var.n1, xo0Var.a, null, xo0Var.H0);
                qq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ro0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b4) {
                            case 0:
                                fj5 fj5Var = xo0Var2.X1.r;
                                if (fj5Var != null) {
                                    fj5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                fj5 fj5Var2 = xo0Var2.X1.r;
                                if (fj5Var2 != null) {
                                    fj5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                qq8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: so0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b4) {
                            case 0:
                                fj5 fj5Var = xo0Var2.X1.r;
                                if (fj5Var != null) {
                                    fj5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                fj5 fj5Var2 = xo0Var2.X1.r;
                                if (fj5Var2 != null) {
                                    fj5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                qq8Var.show();
                break;
            default:
                qq8 qq8Var2 = new qq8(xo0Var.n1, xo0Var.a, null, xo0Var.H0);
                qq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ro0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        xo0 xo0Var2 = xo0Var;
                        switch (b4) {
                            case 0:
                                fj5 fj5Var = xo0Var2.X1.r;
                                if (fj5Var != null) {
                                    fj5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                fj5 fj5Var2 = xo0Var2.X1.r;
                                if (fj5Var2 != null) {
                                    fj5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                qq8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: so0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        xo0 xo0Var2 = xo0Var;
                        switch (b4) {
                            case 0:
                                fj5 fj5Var = xo0Var2.X1.r;
                                if (fj5Var != null) {
                                    fj5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                fj5 fj5Var2 = xo0Var2.X1.r;
                                if (fj5Var2 != null) {
                                    fj5Var2.setPaused(true);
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
