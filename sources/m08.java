// default package

import org.telegram.tlgen.TLMethod_feed_readFeed;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c18 b;
    public final /* synthetic */ y08 c;

    public /* synthetic */ m08(c18 c18Var, y08 y08Var, byte b) {
        this.a = b;
        this.b = c18Var;
        this.c = y08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y08 y08Var = this.c;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                c18Var.z1(y08Var);
                break;
            default:
                c18Var.getClass();
                y08Var.K = null;
                TLMethod_feed_readFeed tLMethod_feed_readFeed = new TLMethod_feed_readFeed();
                tLMethod_feed_readFeed.max_position = y08Var.J;
                c18Var.getConnectionsManager().sendRequest(tLMethod_feed_readFeed, new g08(c18Var, (byte) 1));
                break;
        }
    }
}
