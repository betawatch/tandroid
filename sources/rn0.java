// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                gl.u1(ao0Var.n1);
                break;
            case 1:
                ep7.f(pdc.t0).k(ep7.X2, ao0Var.W1, Boolean.TRUE);
                break;
            case 2:
                ep7.f(pdc.t0).k(ep7.X2, ao0Var.W1, Boolean.FALSE);
                break;
            case 3:
                on8 on8Var = new on8(ao0Var.r1, ao0Var.a, null, ao0Var.J0);
                on8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: un0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b4) {
                            case 0:
                                jg5 jg5Var = ao0Var2.b2.r;
                                if (jg5Var != null) {
                                    jg5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                jg5 jg5Var2 = ao0Var2.b2.r;
                                if (jg5Var2 != null) {
                                    jg5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                on8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: vn0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        ao0 ao0Var2 = ao0Var;
                        switch (b4) {
                            case 0:
                                jg5 jg5Var = ao0Var2.b2.r;
                                if (jg5Var != null) {
                                    jg5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                jg5 jg5Var2 = ao0Var2.b2.r;
                                if (jg5Var2 != null) {
                                    jg5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                on8Var.show();
                break;
            default:
                on8 on8Var2 = new on8(ao0Var.r1, ao0Var.a, null, ao0Var.J0);
                on8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: un0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        ao0 ao0Var2 = ao0Var;
                        switch (b4) {
                            case 0:
                                jg5 jg5Var = ao0Var2.b2.r;
                                if (jg5Var != null) {
                                    jg5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                jg5 jg5Var2 = ao0Var2.b2.r;
                                if (jg5Var2 != null) {
                                    jg5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                on8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: vn0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        ao0 ao0Var2 = ao0Var;
                        switch (b4) {
                            case 0:
                                jg5 jg5Var = ao0Var2.b2.r;
                                if (jg5Var != null) {
                                    jg5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                jg5 jg5Var2 = ao0Var2.b2.r;
                                if (jg5Var2 != null) {
                                    jg5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                on8Var2.show();
                break;
        }
    }
}
