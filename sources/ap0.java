// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                sv7.f(glc.t0).k(sv7.Y2, jp0Var.S1, Boolean.TRUE);
                break;
            case 2:
                sv7.f(glc.t0).k(sv7.Y2, jp0Var.S1, Boolean.FALSE);
                break;
            case 3:
                fu8 fu8Var = new fu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                fu8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                vl5 vl5Var = jp0Var2.X1.r;
                                if (vl5Var != null) {
                                    vl5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                vl5 vl5Var2 = jp0Var2.X1.r;
                                if (vl5Var2 != null) {
                                    vl5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                fu8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ep0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                vl5 vl5Var = jp0Var2.X1.r;
                                if (vl5Var != null) {
                                    vl5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                vl5 vl5Var2 = jp0Var2.X1.r;
                                if (vl5Var2 != null) {
                                    vl5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                fu8Var.show();
                break;
            default:
                fu8 fu8Var2 = new fu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                fu8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                vl5 vl5Var = jp0Var2.X1.r;
                                if (vl5Var != null) {
                                    vl5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                vl5 vl5Var2 = jp0Var2.X1.r;
                                if (vl5Var2 != null) {
                                    vl5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                fu8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ep0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                vl5 vl5Var = jp0Var2.X1.r;
                                if (vl5Var != null) {
                                    vl5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                vl5 vl5Var2 = jp0Var2.X1.r;
                                if (vl5Var2 != null) {
                                    vl5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                fu8Var2.show();
                break;
        }
    }
}
