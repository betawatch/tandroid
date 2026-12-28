// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp0 b;

    public /* synthetic */ pp0(yp0 yp0Var, byte b) {
        this.a = b;
        this.b = yp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final yp0 yp0Var = this.b;
        switch (b) {
            case 0:
                nm.x1(yp0Var.m1);
                break;
            case 1:
                yv7.f(b6f.w0).k(yv7.Y2, yp0Var.V1, Boolean.TRUE);
                break;
            case 2:
                yv7.f(b6f.w0).k(yv7.Y2, yp0Var.V1, Boolean.FALSE);
                break;
            case 3:
                xt8 xt8Var = new xt8(yp0Var.q1, yp0Var.a, null, yp0Var.K0);
                xt8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        yp0 yp0Var2 = yp0Var;
                        switch (b4) {
                            case 0:
                                yl5 yl5Var = yp0Var2.a2.r;
                                if (yl5Var != null) {
                                    yl5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                yl5 yl5Var2 = yp0Var2.a2.r;
                                if (yl5Var2 != null) {
                                    yl5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                xt8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        yp0 yp0Var2 = yp0Var;
                        switch (b4) {
                            case 0:
                                yl5 yl5Var = yp0Var2.a2.r;
                                if (yl5Var != null) {
                                    yl5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                yl5 yl5Var2 = yp0Var2.a2.r;
                                if (yl5Var2 != null) {
                                    yl5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                xt8Var.show();
                break;
            default:
                xt8 xt8Var2 = new xt8(yp0Var.q1, yp0Var.a, null, yp0Var.K0);
                xt8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        yp0 yp0Var2 = yp0Var;
                        switch (b4) {
                            case 0:
                                yl5 yl5Var = yp0Var2.a2.r;
                                if (yl5Var != null) {
                                    yl5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                yl5 yl5Var2 = yp0Var2.a2.r;
                                if (yl5Var2 != null) {
                                    yl5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                xt8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        yp0 yp0Var2 = yp0Var;
                        switch (b4) {
                            case 0:
                                yl5 yl5Var = yp0Var2.a2.r;
                                if (yl5Var != null) {
                                    yl5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                yl5 yl5Var2 = yp0Var2.a2.r;
                                if (yl5Var2 != null) {
                                    yl5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                xt8Var2.show();
                break;
        }
    }
}
