// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                nr7.f(bgc.t0).k(nr7.W2, lo0Var.S1, Boolean.TRUE);
                break;
            case 2:
                nr7.f(bgc.t0).k(nr7.W2, lo0Var.S1, Boolean.FALSE);
                break;
            case 3:
                aq8 aq8Var = new aq8(lo0Var.n1, lo0Var.a, null, lo0Var.H0);
                aq8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fo0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b4) {
                            case 0:
                                li5 li5Var = lo0Var2.X1.r;
                                if (li5Var != null) {
                                    li5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                li5 li5Var2 = lo0Var2.X1.r;
                                if (li5Var2 != null) {
                                    li5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                aq8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: go0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        lo0 lo0Var2 = lo0Var;
                        switch (b4) {
                            case 0:
                                li5 li5Var = lo0Var2.X1.r;
                                if (li5Var != null) {
                                    li5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                li5 li5Var2 = lo0Var2.X1.r;
                                if (li5Var2 != null) {
                                    li5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                aq8Var.show();
                break;
            default:
                aq8 aq8Var2 = new aq8(lo0Var.n1, lo0Var.a, null, lo0Var.H0);
                aq8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fo0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        lo0 lo0Var2 = lo0Var;
                        switch (b4) {
                            case 0:
                                li5 li5Var = lo0Var2.X1.r;
                                if (li5Var != null) {
                                    li5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                li5 li5Var2 = lo0Var2.X1.r;
                                if (li5Var2 != null) {
                                    li5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                aq8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: go0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        lo0 lo0Var2 = lo0Var;
                        switch (b4) {
                            case 0:
                                li5 li5Var = lo0Var2.X1.r;
                                if (li5Var != null) {
                                    li5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                li5 li5Var2 = lo0Var2.X1.r;
                                if (li5Var2 != null) {
                                    li5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                aq8Var2.show();
                break;
        }
    }
}
