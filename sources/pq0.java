// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq0 b;

    public /* synthetic */ pq0(yq0 yq0Var, byte b) {
        this.a = b;
        this.b = yq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final yq0 yq0Var = this.b;
        switch (b) {
            case 0:
                cn.x1(yq0Var.m1);
                break;
            case 1:
                v28.f(yuc.w0).k(v28.Y2, yq0Var.V1, Boolean.TRUE);
                break;
            case 2:
                v28.f(yuc.w0).k(v28.Y2, yq0Var.V1, Boolean.FALSE);
                break;
            case 3:
                n19 n19Var = new n19(yq0Var.q1, yq0Var.a, null, yq0Var.K0);
                n19Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sq0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        yq0 yq0Var2 = yq0Var;
                        switch (b4) {
                            case 0:
                                sr5 sr5Var = yq0Var2.a2.r;
                                if (sr5Var != null) {
                                    sr5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                sr5 sr5Var2 = yq0Var2.a2.r;
                                if (sr5Var2 != null) {
                                    sr5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                n19Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tq0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        yq0 yq0Var2 = yq0Var;
                        switch (b4) {
                            case 0:
                                sr5 sr5Var = yq0Var2.a2.r;
                                if (sr5Var != null) {
                                    sr5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                sr5 sr5Var2 = yq0Var2.a2.r;
                                if (sr5Var2 != null) {
                                    sr5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                n19Var.show();
                break;
            default:
                n19 n19Var2 = new n19(yq0Var.q1, yq0Var.a, null, yq0Var.K0);
                n19Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sq0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        yq0 yq0Var2 = yq0Var;
                        switch (b4) {
                            case 0:
                                sr5 sr5Var = yq0Var2.a2.r;
                                if (sr5Var != null) {
                                    sr5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                sr5 sr5Var2 = yq0Var2.a2.r;
                                if (sr5Var2 != null) {
                                    sr5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                n19Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tq0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        yq0 yq0Var2 = yq0Var;
                        switch (b4) {
                            case 0:
                                sr5 sr5Var = yq0Var2.a2.r;
                                if (sr5Var != null) {
                                    sr5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                sr5 sr5Var2 = yq0Var2.a2.r;
                                if (sr5Var2 != null) {
                                    sr5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                n19Var2.show();
                break;
        }
    }
}
