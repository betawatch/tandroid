// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ka6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y78 b;

    public /* synthetic */ ka6(y78 y78Var, byte b) {
        this.a = b;
        this.b = y78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y78 y78Var = this.b;
        switch (b) {
            case 0:
                y78Var.a();
                break;
            case 1:
                if (y78Var.S != null && !y78Var.b0) {
                    pm.r(y78Var.c0);
                    y78Var.b0 = true;
                    hke hkeVar = new hke();
                    hkeVar.call = y78Var.S;
                    ConnectionsManager.getInstance(y78Var.R).sendRequestTyped(hkeVar, new mc((byte) 0), new de2(y78Var, hkeVar, (byte) 28));
                    break;
                }
                break;
            case 2:
                pm.r(y78Var.h0);
                w31 w31Var = y78Var.d0;
                if (w31Var != null) {
                    w31Var.b();
                    y78Var.d0 = null;
                }
                long j = y78Var.V;
                if (j <= 0) {
                    y78Var.i();
                    break;
                } else {
                    y78Var.V = 0L;
                    y78Var.W = true;
                    y78Var.n(new h1d(), j);
                    break;
                }
            default:
                y78Var.e.O(true);
                y78Var.n.O(true);
                break;
        }
    }
}
