// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq0 b;

    public /* synthetic */ mq0(vq0 vq0Var, byte b) {
        this.a = b;
        this.b = vq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final vq0 vq0Var = this.b;
        switch (b) {
            case 0:
                an.x1(vq0Var.m1);
                break;
            case 1:
                q28.f(aee.w0).k(q28.Y2, vq0Var.V1, Boolean.TRUE);
                break;
            case 2:
                q28.f(aee.w0).k(q28.Y2, vq0Var.V1, Boolean.FALSE);
                break;
            case 3:
                j19 j19Var = new j19(vq0Var.q1, vq0Var.a, null, vq0Var.K0);
                j19Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: pq0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        vq0 vq0Var2 = vq0Var;
                        switch (b4) {
                            case 0:
                                lr5 lr5Var = vq0Var2.a2.r;
                                if (lr5Var != null) {
                                    lr5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                lr5 lr5Var2 = vq0Var2.a2.r;
                                if (lr5Var2 != null) {
                                    lr5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                j19Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: qq0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        vq0 vq0Var2 = vq0Var;
                        switch (b4) {
                            case 0:
                                lr5 lr5Var = vq0Var2.a2.r;
                                if (lr5Var != null) {
                                    lr5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                lr5 lr5Var2 = vq0Var2.a2.r;
                                if (lr5Var2 != null) {
                                    lr5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                j19Var.show();
                break;
            default:
                j19 j19Var2 = new j19(vq0Var.q1, vq0Var.a, null, vq0Var.K0);
                j19Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: pq0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        vq0 vq0Var2 = vq0Var;
                        switch (b4) {
                            case 0:
                                lr5 lr5Var = vq0Var2.a2.r;
                                if (lr5Var != null) {
                                    lr5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                lr5 lr5Var2 = vq0Var2.a2.r;
                                if (lr5Var2 != null) {
                                    lr5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                j19Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: qq0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        vq0 vq0Var2 = vq0Var;
                        switch (b4) {
                            case 0:
                                lr5 lr5Var = vq0Var2.a2.r;
                                if (lr5Var != null) {
                                    lr5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                lr5 lr5Var2 = vq0Var2.a2.r;
                                if (lr5Var2 != null) {
                                    lr5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                j19Var2.show();
                break;
        }
    }
}
