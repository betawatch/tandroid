// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ov7.f(wkc.t0).k(ov7.Y2, jp0Var.S1, Boolean.TRUE);
                break;
            case 2:
                ov7.f(wkc.t0).k(ov7.Y2, jp0Var.S1, Boolean.FALSE);
                break;
            case 3:
                bu8 bu8Var = new bu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                bu8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                sl5 sl5Var = jp0Var2.X1.r;
                                if (sl5Var != null) {
                                    sl5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                sl5 sl5Var2 = jp0Var2.X1.r;
                                if (sl5Var2 != null) {
                                    sl5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bu8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ep0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                sl5 sl5Var = jp0Var2.X1.r;
                                if (sl5Var != null) {
                                    sl5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                sl5 sl5Var2 = jp0Var2.X1.r;
                                if (sl5Var2 != null) {
                                    sl5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bu8Var.show();
                break;
            default:
                bu8 bu8Var2 = new bu8(jp0Var.n1, jp0Var.a, null, jp0Var.H0);
                bu8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                sl5 sl5Var = jp0Var2.X1.r;
                                if (sl5Var != null) {
                                    sl5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                sl5 sl5Var2 = jp0Var2.X1.r;
                                if (sl5Var2 != null) {
                                    sl5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bu8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ep0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        jp0 jp0Var2 = jp0Var;
                        switch (b4) {
                            case 0:
                                sl5 sl5Var = jp0Var2.X1.r;
                                if (sl5Var != null) {
                                    sl5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                sl5 sl5Var2 = jp0Var2.X1.r;
                                if (sl5Var2 != null) {
                                    sl5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bu8Var2.show();
                break;
        }
    }
}
