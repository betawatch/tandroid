// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp0 b;

    public /* synthetic */ ip0(rp0 rp0Var, byte b) {
        this.a = b;
        this.b = rp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final rp0 rp0Var = this.b;
        switch (b) {
            case 0:
                pm.x1(rp0Var.m1);
                break;
            case 1:
                ws7.f(zhf.w0).k(ws7.Y2, rp0Var.V1, Boolean.TRUE);
                break;
            case 2:
                ws7.f(zhf.w0).k(ws7.Y2, rp0Var.V1, Boolean.FALSE);
                break;
            case 3:
                sq8 sq8Var = new sq8(rp0Var.q1, rp0Var.a, null, rp0Var.K0);
                sq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        rp0 rp0Var2 = rp0Var;
                        switch (b4) {
                            case 0:
                                wi5 wi5Var = rp0Var2.a2.r;
                                if (wi5Var != null) {
                                    wi5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                wi5 wi5Var2 = rp0Var2.a2.r;
                                if (wi5Var2 != null) {
                                    wi5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                sq8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: mp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        rp0 rp0Var2 = rp0Var;
                        switch (b4) {
                            case 0:
                                wi5 wi5Var = rp0Var2.a2.r;
                                if (wi5Var != null) {
                                    wi5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                wi5 wi5Var2 = rp0Var2.a2.r;
                                if (wi5Var2 != null) {
                                    wi5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                sq8Var.show();
                break;
            default:
                sq8 sq8Var2 = new sq8(rp0Var.q1, rp0Var.a, null, rp0Var.K0);
                sq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        rp0 rp0Var2 = rp0Var;
                        switch (b4) {
                            case 0:
                                wi5 wi5Var = rp0Var2.a2.r;
                                if (wi5Var != null) {
                                    wi5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                wi5 wi5Var2 = rp0Var2.a2.r;
                                if (wi5Var2 != null) {
                                    wi5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                sq8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: mp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        rp0 rp0Var2 = rp0Var;
                        switch (b4) {
                            case 0:
                                wi5 wi5Var = rp0Var2.a2.r;
                                if (wi5Var != null) {
                                    wi5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                wi5 wi5Var2 = rp0Var2.a2.r;
                                if (wi5Var2 != null) {
                                    wi5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                sq8Var2.show();
                break;
        }
    }
}
