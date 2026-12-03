// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq7 b;
    public final /* synthetic */ tq7 c;

    public /* synthetic */ dq7(wq7 wq7Var, tq7 tq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
        this.c = tq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tq7 tq7Var = this.c;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                wq7Var.T0(tq7Var);
                break;
            default:
                wq7Var.getClass();
                tq7Var.H = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = tq7Var.G;
                wq7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new cq7(wq7Var, (byte) 1));
                break;
        }
    }
}
