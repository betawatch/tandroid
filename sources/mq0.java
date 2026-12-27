// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                e38.f(mfe.w0).k(e38.Y2, vq0Var.V1, Boolean.TRUE);
                break;
            case 2:
                e38.f(mfe.w0).k(e38.Y2, vq0Var.V1, Boolean.FALSE);
                break;
            case 3:
                j29 j29Var = new j29(vq0Var.q1, vq0Var.a, null, vq0Var.K0);
                j29Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: pq0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        vq0 vq0Var2 = vq0Var;
                        switch (b4) {
                            case 0:
                                nr5 nr5Var = vq0Var2.a2.r;
                                if (nr5Var != null) {
                                    nr5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                nr5 nr5Var2 = vq0Var2.a2.r;
                                if (nr5Var2 != null) {
                                    nr5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                j29Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: qq0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        vq0 vq0Var2 = vq0Var;
                        switch (b4) {
                            case 0:
                                nr5 nr5Var = vq0Var2.a2.r;
                                if (nr5Var != null) {
                                    nr5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                nr5 nr5Var2 = vq0Var2.a2.r;
                                if (nr5Var2 != null) {
                                    nr5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                j29Var.show();
                break;
            default:
                j29 j29Var2 = new j29(vq0Var.q1, vq0Var.a, null, vq0Var.K0);
                j29Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: pq0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        vq0 vq0Var2 = vq0Var;
                        switch (b4) {
                            case 0:
                                nr5 nr5Var = vq0Var2.a2.r;
                                if (nr5Var != null) {
                                    nr5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                nr5 nr5Var2 = vq0Var2.a2.r;
                                if (nr5Var2 != null) {
                                    nr5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                j29Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: qq0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        vq0 vq0Var2 = vq0Var;
                        switch (b4) {
                            case 0:
                                nr5 nr5Var = vq0Var2.a2.r;
                                if (nr5Var != null) {
                                    nr5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                nr5 nr5Var2 = vq0Var2.a2.r;
                                if (nr5Var2 != null) {
                                    nr5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                j29Var2.show();
                break;
        }
    }
}
