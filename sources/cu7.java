// default package

import org.telegram.tlgen.TLMethod_feed_readFeed;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su7 b;
    public final /* synthetic */ ou7 c;

    public /* synthetic */ cu7(su7 su7Var, ou7 ou7Var, byte b) {
        this.a = b;
        this.b = su7Var;
        this.c = ou7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ou7 ou7Var = this.c;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                su7Var.s1(ou7Var);
                break;
            default:
                su7Var.getClass();
                ou7Var.K = null;
                TLMethod_feed_readFeed tLMethod_feed_readFeed = new TLMethod_feed_readFeed();
                tLMethod_feed_readFeed.max_position = ou7Var.J;
                su7Var.getConnectionsManager().sendRequest(tLMethod_feed_readFeed, new vt7(su7Var, (byte) 1));
                break;
        }
    }
}
