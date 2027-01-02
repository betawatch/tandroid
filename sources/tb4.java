// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class tb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc4 b;

    public /* synthetic */ tb4(dc4 dc4Var, byte b) {
        this.a = b;
        this.b = dc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dc4 dc4Var = this.b;
        switch (b) {
            case 0:
                if (dc4Var.X == 1 && !dc4Var.Y) {
                    dc4Var.s(-1);
                    break;
                }
                break;
            case 1:
                if (dc4Var.j) {
                    if (i21.a) {
                        xc4.b("debug_loading: " + dc4Var.I0.getName() + " pause operation, clear requests");
                    }
                    dc4Var.e(null, false, true);
                    break;
                } else {
                    for (int i = 0; i < dc4Var.D0.size(); i++) {
                        ConnectionsManager.getInstance(dc4Var.Q).failNotRunningRequest(((cc4) dc4Var.D0.get(i)).a);
                    }
                    break;
                }
            case 2:
                if (dc4Var.X == 5) {
                    dc4Var.j(1, false);
                    break;
                }
                break;
            case 3:
                dc4Var.C0.clear();
                break;
            case 4:
                dc4Var.m();
                sc4.I(dc4Var.Q).e(null, null, null, null, null, dc4Var.r);
                break;
            case 5:
                dc4Var.j(0, false);
                break;
            case 6:
                dc4Var.s(-1);
                break;
            default:
                if (dc4Var.X != 3) {
                    byte b2 = 2;
                    if (dc4Var.X != 2) {
                        dc4Var.X = (byte) 5;
                        tb4 tb4Var = new tb4(dc4Var, b2);
                        xc4.b("cancelRequests with callback");
                        if (dc4Var.D0 != null) {
                            int[] iArr = new int[1];
                            for (int i2 = 0; i2 < dc4Var.D0.size(); i2++) {
                                cc4 cc4Var = (cc4) dc4Var.D0.get(i2);
                                if (cc4Var.a != 0) {
                                    cc4Var.k = true;
                                    cc4Var.m = new qu2(cc4Var, iArr, tb4Var, (byte) 25);
                                    iArr[0] = iArr[0] + 1;
                                    xc4.b("cancelRequests cancel " + cc4Var.a + " with callback");
                                    ConnectionsManager.getInstance(dc4Var.Q).cancelRequest(cc4Var.a, true, new xb4(cc4Var, (byte) 1));
                                }
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }
}
