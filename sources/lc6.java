// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class lc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra8 b;

    public /* synthetic */ lc6(ra8 ra8Var, byte b) {
        this.a = b;
        this.b = ra8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ra8 ra8Var = this.b;
        switch (b) {
            case 0:
                ra8Var.a();
                break;
            case 1:
                if (ra8Var.S != null && !ra8Var.b0) {
                    pm.r(ra8Var.c0);
                    ra8Var.b0 = true;
                    zje zjeVar = new zje();
                    zjeVar.call = ra8Var.S;
                    ConnectionsManager.getInstance(ra8Var.R).sendRequestTyped(zjeVar, new mc((byte) 0), new ye2(ra8Var, zjeVar, (byte) 28));
                    break;
                }
                break;
            case 2:
                pm.r(ra8Var.h0);
                c41 c41Var = ra8Var.d0;
                if (c41Var != null) {
                    c41Var.b();
                    ra8Var.d0 = null;
                }
                long j = ra8Var.V;
                if (j <= 0) {
                    ra8Var.i();
                    break;
                } else {
                    ra8Var.V = 0L;
                    ra8Var.W = true;
                    ra8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                ra8Var.e.O(true);
                ra8Var.n.O(true);
                break;
        }
    }
}
