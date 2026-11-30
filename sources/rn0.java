// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ao0 b;

    public /* synthetic */ rn0(ao0 ao0Var, byte b) {
        this.a = b;
        this.b = ao0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final ao0 ao0Var = this.b;
        switch (b) {
            case 0:
                hl.u1(ao0Var.n1);
                break;
            case 1:
                lq7.f(wec.t0).k(lq7.W2, ao0Var.W1, Boolean.TRUE);
                break;
            case 2:
                lq7.f(wec.t0).k(lq7.W2, ao0Var.W1, Boolean.FALSE);
                break;
            case 3:
                wo8 wo8Var = new wo8(ao0Var.r1, ao0Var.a, null, ao0Var.J0);
                wo8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: un0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b4) {
                            case 0:
                                nh5 nh5Var = ao0Var2.b2.r;
                                if (nh5Var != null) {
                                    nh5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                nh5 nh5Var2 = ao0Var2.b2.r;
                                if (nh5Var2 != null) {
                                    nh5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                wo8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: vn0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b4) {
                            case 0:
                                nh5 nh5Var = ao0Var2.b2.r;
                                if (nh5Var != null) {
                                    nh5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                nh5 nh5Var2 = ao0Var2.b2.r;
                                if (nh5Var2 != null) {
                                    nh5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                wo8Var.show();
                break;
            default:
                wo8 wo8Var2 = new wo8(ao0Var.r1, ao0Var.a, null, ao0Var.J0);
                wo8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: un0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        ao0 ao0Var2 = ao0Var;
                        switch (b4) {
                            case 0:
                                nh5 nh5Var = ao0Var2.b2.r;
                                if (nh5Var != null) {
                                    nh5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                nh5 nh5Var2 = ao0Var2.b2.r;
                                if (nh5Var2 != null) {
                                    nh5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                wo8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: vn0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        ao0 ao0Var2 = ao0Var;
                        switch (b4) {
                            case 0:
                                nh5 nh5Var = ao0Var2.b2.r;
                                if (nh5Var != null) {
                                    nh5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                nh5 nh5Var2 = ao0Var2.b2.r;
                                if (nh5Var2 != null) {
                                    nh5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                wo8Var2.show();
                break;
        }
    }
}
