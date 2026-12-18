// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp0 b;

    public /* synthetic */ qp0(zp0 zp0Var, byte b) {
        this.a = b;
        this.b = zp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final zp0 zp0Var = this.b;
        switch (b) {
            case 0:
                cm.w1(zp0Var.m1);
                break;
            case 1:
                v18.f(ztc.w0).k(v18.Y2, zp0Var.V1, Boolean.TRUE);
                break;
            case 2:
                v18.f(ztc.w0).k(v18.Y2, zp0Var.V1, Boolean.FALSE);
                break;
            case 3:
                z09 z09Var = new z09(zp0Var.q1, zp0Var.a, null, zp0Var.K0);
                z09Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        zp0 zp0Var2 = zp0Var;
                        switch (b4) {
                            case 0:
                                pq5 pq5Var = zp0Var2.a2.r;
                                if (pq5Var != null) {
                                    pq5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                pq5 pq5Var2 = zp0Var2.a2.r;
                                if (pq5Var2 != null) {
                                    pq5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                z09Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: up0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        zp0 zp0Var2 = zp0Var;
                        switch (b4) {
                            case 0:
                                pq5 pq5Var = zp0Var2.a2.r;
                                if (pq5Var != null) {
                                    pq5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                pq5 pq5Var2 = zp0Var2.a2.r;
                                if (pq5Var2 != null) {
                                    pq5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                z09Var.show();
                break;
            default:
                z09 z09Var2 = new z09(zp0Var.q1, zp0Var.a, null, zp0Var.K0);
                z09Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        zp0 zp0Var2 = zp0Var;
                        switch (b4) {
                            case 0:
                                pq5 pq5Var = zp0Var2.a2.r;
                                if (pq5Var != null) {
                                    pq5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                pq5 pq5Var2 = zp0Var2.a2.r;
                                if (pq5Var2 != null) {
                                    pq5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                z09Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: up0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        zp0 zp0Var2 = zp0Var;
                        switch (b4) {
                            case 0:
                                pq5 pq5Var = zp0Var2.a2.r;
                                if (pq5Var != null) {
                                    pq5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                pq5 pq5Var2 = zp0Var2.a2.r;
                                if (pq5Var2 != null) {
                                    pq5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                z09Var2.show();
                break;
        }
    }
}
