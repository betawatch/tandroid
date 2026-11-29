// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap0 b;

    public /* synthetic */ ro0(ap0 ap0Var, byte b) {
        this.a = b;
        this.b = ap0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final ap0 ap0Var = this.b;
        switch (b) {
            case 0:
                hm.t1(ap0Var.n1);
                break;
            case 1:
                op7.f(aec.t0).k(op7.W2, ap0Var.W1, Boolean.TRUE);
                break;
            case 2:
                op7.f(aec.t0).k(op7.W2, ap0Var.W1, Boolean.FALSE);
                break;
            case 3:
                wn8 wn8Var = new wn8(ap0Var.r1, ap0Var.a, null, ap0Var.J0);
                wn8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: uo0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        ap0 ap0Var2 = ap0Var;
                        switch (b4) {
                            case 0:
                                eh5 eh5Var = ap0Var2.b2.r;
                                if (eh5Var != null) {
                                    eh5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                eh5 eh5Var2 = ap0Var2.b2.r;
                                if (eh5Var2 != null) {
                                    eh5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                wn8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: vo0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        ap0 ap0Var2 = ap0Var;
                        switch (b4) {
                            case 0:
                                eh5 eh5Var = ap0Var2.b2.r;
                                if (eh5Var != null) {
                                    eh5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                eh5 eh5Var2 = ap0Var2.b2.r;
                                if (eh5Var2 != null) {
                                    eh5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                wn8Var.show();
                break;
            default:
                wn8 wn8Var2 = new wn8(ap0Var.r1, ap0Var.a, null, ap0Var.J0);
                wn8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: uo0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        ap0 ap0Var2 = ap0Var;
                        switch (b4) {
                            case 0:
                                eh5 eh5Var = ap0Var2.b2.r;
                                if (eh5Var != null) {
                                    eh5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                eh5 eh5Var2 = ap0Var2.b2.r;
                                if (eh5Var2 != null) {
                                    eh5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                wn8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: vo0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        ap0 ap0Var2 = ap0Var;
                        switch (b4) {
                            case 0:
                                eh5 eh5Var = ap0Var2.b2.r;
                                if (eh5Var != null) {
                                    eh5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                eh5 eh5Var2 = ap0Var2.b2.r;
                                if (eh5Var2 != null) {
                                    eh5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                wn8Var2.show();
                break;
        }
    }
}
