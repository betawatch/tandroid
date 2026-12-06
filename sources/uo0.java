// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp0 b;

    public /* synthetic */ uo0(dp0 dp0Var, byte b) {
        this.a = b;
        this.b = dp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final dp0 dp0Var = this.b;
        switch (b) {
            case 0:
                ul.v1(dp0Var.j1);
                break;
            case 1:
                yt7.f(uic.t0).k(yt7.Y2, dp0Var.S1, Boolean.TRUE);
                break;
            case 2:
                yt7.f(uic.t0).k(yt7.Y2, dp0Var.S1, Boolean.FALSE);
                break;
            case 3:
                gs8 gs8Var = new gs8(dp0Var.n1, dp0Var.a, null, dp0Var.H0);
                gs8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: xo0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        dp0 dp0Var2 = dp0Var;
                        switch (b4) {
                            case 0:
                                uj5 uj5Var = dp0Var2.X1.r;
                                if (uj5Var != null) {
                                    uj5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                uj5 uj5Var2 = dp0Var2.X1.r;
                                if (uj5Var2 != null) {
                                    uj5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                gs8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: yo0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        dp0 dp0Var2 = dp0Var;
                        switch (b4) {
                            case 0:
                                uj5 uj5Var = dp0Var2.X1.r;
                                if (uj5Var != null) {
                                    uj5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                uj5 uj5Var2 = dp0Var2.X1.r;
                                if (uj5Var2 != null) {
                                    uj5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                gs8Var.show();
                break;
            default:
                gs8 gs8Var2 = new gs8(dp0Var.n1, dp0Var.a, null, dp0Var.H0);
                gs8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: xo0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        dp0 dp0Var2 = dp0Var;
                        switch (b4) {
                            case 0:
                                uj5 uj5Var = dp0Var2.X1.r;
                                if (uj5Var != null) {
                                    uj5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                uj5 uj5Var2 = dp0Var2.X1.r;
                                if (uj5Var2 != null) {
                                    uj5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                gs8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: yo0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        dp0 dp0Var2 = dp0Var;
                        switch (b4) {
                            case 0:
                                uj5 uj5Var = dp0Var2.X1.r;
                                if (uj5Var != null) {
                                    uj5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                uj5 uj5Var2 = dp0Var2.X1.r;
                                if (uj5Var2 != null) {
                                    uj5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                gs8Var2.show();
                break;
        }
    }
}
