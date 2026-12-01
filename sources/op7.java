// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;
    public final /* synthetic */ eq7 c;

    public /* synthetic */ op7(hq7 hq7Var, eq7 eq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
        this.c = eq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eq7 eq7Var = this.c;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.R0(eq7Var);
                break;
            default:
                hq7Var.getClass();
                eq7Var.H = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = eq7Var.G;
                hq7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new np7(hq7Var, (byte) 1));
                break;
        }
    }
}
