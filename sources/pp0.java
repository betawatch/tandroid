// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp0 b;

    public /* synthetic */ pp0(yp0 yp0Var, byte b) {
        this.a = b;
        this.b = yp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final yp0 yp0Var = this.b;
        switch (b) {
            case 0:
                nm.x1(yp0Var.m1);
                break;
            case 1:
                ex7.f(t9f.w0).k(ex7.Y2, yp0Var.V1, Boolean.TRUE);
                break;
            case 2:
                ex7.f(t9f.w0).k(ex7.Y2, yp0Var.V1, Boolean.FALSE);
                break;
            case 3:
                pv8 pv8Var = new pv8(yp0Var.q1, yp0Var.a, null, yp0Var.K0);
                pv8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        yp0 yp0Var2 = yp0Var;
                        switch (b4) {
                            case 0:
                                am5 am5Var = yp0Var2.a2.r;
                                if (am5Var != null) {
                                    am5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                am5 am5Var2 = yp0Var2.a2.r;
                                if (am5Var2 != null) {
                                    am5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                pv8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        yp0 yp0Var2 = yp0Var;
                        switch (b4) {
                            case 0:
                                am5 am5Var = yp0Var2.a2.r;
                                if (am5Var != null) {
                                    am5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                am5 am5Var2 = yp0Var2.a2.r;
                                if (am5Var2 != null) {
                                    am5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                pv8Var.show();
                break;
            default:
                pv8 pv8Var2 = new pv8(yp0Var.q1, yp0Var.a, null, yp0Var.K0);
                pv8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        yp0 yp0Var2 = yp0Var;
                        switch (b4) {
                            case 0:
                                am5 am5Var = yp0Var2.a2.r;
                                if (am5Var != null) {
                                    am5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                am5 am5Var2 = yp0Var2.a2.r;
                                if (am5Var2 != null) {
                                    am5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                pv8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        yp0 yp0Var2 = yp0Var;
                        switch (b4) {
                            case 0:
                                am5 am5Var = yp0Var2.a2.r;
                                if (am5Var != null) {
                                    am5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                am5 am5Var2 = yp0Var2.a2.r;
                                if (am5Var2 != null) {
                                    am5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                pv8Var2.show();
                break;
        }
    }
}
