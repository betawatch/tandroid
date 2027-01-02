// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op0 b;

    public /* synthetic */ fp0(op0 op0Var, byte b) {
        this.a = b;
        this.b = op0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final op0 op0Var = this.b;
        switch (b) {
            case 0:
                pm.x1(op0Var.m1);
                break;
            case 1:
                jq7.f(yhf.w0).k(jq7.Y2, op0Var.V1, Boolean.TRUE);
                break;
            case 2:
                jq7.f(yhf.w0).k(jq7.Y2, op0Var.V1, Boolean.FALSE);
                break;
            case 3:
                sn8 sn8Var = new sn8(op0Var.q1, op0Var.a, null, op0Var.K0);
                sn8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ip0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        op0 op0Var2 = op0Var;
                        switch (b4) {
                            case 0:
                                ah5 ah5Var = op0Var2.a2.r;
                                if (ah5Var != null) {
                                    ah5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                ah5 ah5Var2 = op0Var2.a2.r;
                                if (ah5Var2 != null) {
                                    ah5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                sn8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: jp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        op0 op0Var2 = op0Var;
                        switch (b4) {
                            case 0:
                                ah5 ah5Var = op0Var2.a2.r;
                                if (ah5Var != null) {
                                    ah5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                ah5 ah5Var2 = op0Var2.a2.r;
                                if (ah5Var2 != null) {
                                    ah5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                sn8Var.show();
                break;
            default:
                sn8 sn8Var2 = new sn8(op0Var.q1, op0Var.a, null, op0Var.K0);
                sn8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ip0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        op0 op0Var2 = op0Var;
                        switch (b4) {
                            case 0:
                                ah5 ah5Var = op0Var2.a2.r;
                                if (ah5Var != null) {
                                    ah5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                ah5 ah5Var2 = op0Var2.a2.r;
                                if (ah5Var2 != null) {
                                    ah5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                sn8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: jp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        op0 op0Var2 = op0Var;
                        switch (b4) {
                            case 0:
                                ah5 ah5Var = op0Var2.a2.r;
                                if (ah5Var != null) {
                                    ah5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                ah5 ah5Var2 = op0Var2.a2.r;
                                if (ah5Var2 != null) {
                                    ah5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                sn8Var2.show();
                break;
        }
    }
}
