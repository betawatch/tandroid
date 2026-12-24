// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zq0 b;

    public /* synthetic */ qq0(zq0 zq0Var, byte b) {
        this.a = b;
        this.b = zq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final zq0 zq0Var = this.b;
        switch (b) {
            case 0:
                cn.x1(zq0Var.m1);
                break;
            case 1:
                j38.f(hwc.w0).k(j38.Y2, zq0Var.V1, Boolean.TRUE);
                break;
            case 2:
                j38.f(hwc.w0).k(j38.Y2, zq0Var.V1, Boolean.FALSE);
                break;
            case 3:
                n29 n29Var = new n29(zq0Var.q1, zq0Var.a, null, zq0Var.K0);
                n29Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tq0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        zq0 zq0Var2 = zq0Var;
                        switch (b4) {
                            case 0:
                                wr5 wr5Var = zq0Var2.a2.r;
                                if (wr5Var != null) {
                                    wr5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                wr5 wr5Var2 = zq0Var2.a2.r;
                                if (wr5Var2 != null) {
                                    wr5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                n29Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: uq0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        zq0 zq0Var2 = zq0Var;
                        switch (b4) {
                            case 0:
                                wr5 wr5Var = zq0Var2.a2.r;
                                if (wr5Var != null) {
                                    wr5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                wr5 wr5Var2 = zq0Var2.a2.r;
                                if (wr5Var2 != null) {
                                    wr5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                n29Var.show();
                break;
            default:
                n29 n29Var2 = new n29(zq0Var.q1, zq0Var.a, null, zq0Var.K0);
                n29Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tq0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        zq0 zq0Var2 = zq0Var;
                        switch (b4) {
                            case 0:
                                wr5 wr5Var = zq0Var2.a2.r;
                                if (wr5Var != null) {
                                    wr5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                wr5 wr5Var2 = zq0Var2.a2.r;
                                if (wr5Var2 != null) {
                                    wr5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                n29Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: uq0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        zq0 zq0Var2 = zq0Var;
                        switch (b4) {
                            case 0:
                                wr5 wr5Var = zq0Var2.a2.r;
                                if (wr5Var != null) {
                                    wr5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                wr5 wr5Var2 = zq0Var2.a2.r;
                                if (wr5Var2 != null) {
                                    wr5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                n29Var2.show();
                break;
        }
    }
}
