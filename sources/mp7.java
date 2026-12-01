// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq7 b;
    public final /* synthetic */ dq7 c;

    public /* synthetic */ mp7(gq7 gq7Var, dq7 dq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
        this.c = dq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dq7 dq7Var = this.c;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.L0(dq7Var);
                break;
            default:
                dq7Var.u = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = dq7Var.t;
                gq7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new lp7(gq7Var, (byte) 1));
                break;
        }
    }
}
