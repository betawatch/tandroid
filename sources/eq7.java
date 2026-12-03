// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq7 b;
    public final /* synthetic */ uq7 c;

    public /* synthetic */ eq7(xq7 xq7Var, uq7 uq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
        this.c = uq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uq7 uq7Var = this.c;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                xq7Var.T0(uq7Var);
                break;
            default:
                xq7Var.getClass();
                uq7Var.H = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = uq7Var.G;
                xq7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new dq7(xq7Var, (byte) 1));
                break;
        }
    }
}
