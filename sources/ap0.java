// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp0 b;

    public /* synthetic */ ap0(jp0 jp0Var, byte b) {
        this.a = b;
        this.b = jp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                bm.w1(jp0Var.j1);
                break;
            case 1:
                uv7.f(ilc.t0).k(uv7.Y2, jp0Var.S1, Boolean.TRUE);
                break;
            case 2:
                uv7.f(ilc.t0).k(uv7.Y2, jp0Var.S1, Boolean.FALSE);
                break;
            case 3:
                hu8 hu8Var = new hu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                hu8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                xl5 xl5Var = jp0Var2.X1.r;
                                if (xl5Var != null) {
                                    xl5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                xl5 xl5Var2 = jp0Var2.X1.r;
                                if (xl5Var2 != null) {
                                    xl5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                hu8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ep0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                xl5 xl5Var = jp0Var2.X1.r;
                                if (xl5Var != null) {
                                    xl5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                xl5 xl5Var2 = jp0Var2.X1.r;
                                if (xl5Var2 != null) {
                                    xl5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                hu8Var.show();
                break;
            default:
                hu8 hu8Var2 = new hu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                hu8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                xl5 xl5Var = jp0Var2.X1.r;
                                if (xl5Var != null) {
                                    xl5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                xl5 xl5Var2 = jp0Var2.X1.r;
                                if (xl5Var2 != null) {
                                    xl5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                hu8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ep0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                xl5 xl5Var = jp0Var2.X1.r;
                                if (xl5Var != null) {
                                    xl5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                xl5 xl5Var2 = jp0Var2.X1.r;
                                if (xl5Var2 != null) {
                                    xl5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                hu8Var2.show();
                break;
        }
    }
}
