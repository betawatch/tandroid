// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo0 b;

    public /* synthetic */ co0(lo0 lo0Var, byte b) {
        this.a = b;
        this.b = lo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final lo0 lo0Var = this.b;
        switch (b) {
            case 0:
                gl.u1(lo0Var.j1);
                break;
            case 1:
                or7.f(dgc.t0).k(or7.W2, lo0Var.S1, Boolean.TRUE);
                break;
            case 2:
                or7.f(dgc.t0).k(or7.W2, lo0Var.S1, Boolean.FALSE);
                break;
            case 3:
                bq8 bq8Var = new bq8(lo0Var.n1, lo0Var.a, null, lo0Var.H0);
                bq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fo0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b4) {
                            case 0:
                                ki5 ki5Var = lo0Var2.X1.r;
                                if (ki5Var != null) {
                                    ki5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                ki5 ki5Var2 = lo0Var2.X1.r;
                                if (ki5Var2 != null) {
                                    ki5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bq8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: go0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b4) {
                            case 0:
                                ki5 ki5Var = lo0Var2.X1.r;
                                if (ki5Var != null) {
                                    ki5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                ki5 ki5Var2 = lo0Var2.X1.r;
                                if (ki5Var2 != null) {
                                    ki5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bq8Var.show();
                break;
            default:
                bq8 bq8Var2 = new bq8(lo0Var.n1, lo0Var.a, null, lo0Var.H0);
                bq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fo0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        lo0 lo0Var2 = lo0Var;
                        switch (b4) {
                            case 0:
                                ki5 ki5Var = lo0Var2.X1.r;
                                if (ki5Var != null) {
                                    ki5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                ki5 ki5Var2 = lo0Var2.X1.r;
                                if (ki5Var2 != null) {
                                    ki5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bq8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: go0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        lo0 lo0Var2 = lo0Var;
                        switch (b4) {
                            case 0:
                                ki5 ki5Var = lo0Var2.X1.r;
                                if (ki5Var != null) {
                                    ki5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                ki5 ki5Var2 = lo0Var2.X1.r;
                                if (ki5Var2 != null) {
                                    ki5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bq8Var2.show();
                break;
        }
    }
}
