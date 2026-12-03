// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo0 b;

    public /* synthetic */ oo0(xo0 xo0Var, byte b) {
        this.a = b;
        this.b = xo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final xo0 xo0Var = this.b;
        switch (b) {
            case 0:
                ol.u1(xo0Var.j1);
                break;
            case 1:
                ds7.f(xgc.t0).k(ds7.W2, xo0Var.S1, Boolean.TRUE);
                break;
            case 2:
                ds7.f(xgc.t0).k(ds7.W2, xo0Var.S1, Boolean.FALSE);
                break;
            case 3:
                pq8 pq8Var = new pq8(xo0Var.n1, xo0Var.a, null, xo0Var.H0);
                pq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ro0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b4) {
                            case 0:
                                ej5 ej5Var = xo0Var2.X1.r;
                                if (ej5Var != null) {
                                    ej5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                ej5 ej5Var2 = xo0Var2.X1.r;
                                if (ej5Var2 != null) {
                                    ej5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                pq8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: so0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        xo0 xo0Var2 = xo0Var;
                        switch (b4) {
                            case 0:
                                ej5 ej5Var = xo0Var2.X1.r;
                                if (ej5Var != null) {
                                    ej5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                ej5 ej5Var2 = xo0Var2.X1.r;
                                if (ej5Var2 != null) {
                                    ej5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                pq8Var.show();
                break;
            default:
                pq8 pq8Var2 = new pq8(xo0Var.n1, xo0Var.a, null, xo0Var.H0);
                pq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ro0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        xo0 xo0Var2 = xo0Var;
                        switch (b4) {
                            case 0:
                                ej5 ej5Var = xo0Var2.X1.r;
                                if (ej5Var != null) {
                                    ej5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                ej5 ej5Var2 = xo0Var2.X1.r;
                                if (ej5Var2 != null) {
                                    ej5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                pq8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: so0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        xo0 xo0Var2 = xo0Var;
                        switch (b4) {
                            case 0:
                                ej5 ej5Var = xo0Var2.X1.r;
                                if (ej5Var != null) {
                                    ej5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                ej5 ej5Var2 = xo0Var2.X1.r;
                                if (ej5Var2 != null) {
                                    ej5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                pq8Var2.show();
                break;
        }
    }
}
