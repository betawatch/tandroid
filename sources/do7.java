// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo7 b;
    public final /* synthetic */ oo7 c;

    public /* synthetic */ do7(qo7 qo7Var, oo7 oo7Var, byte b) {
        this.a = b;
        this.b = qo7Var;
        this.c = oo7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oo7 oo7Var = this.c;
        qo7 qo7Var = this.b;
        switch (b) {
            case 0:
                qo7Var.x0(oo7Var);
                break;
            default:
                oo7Var.t = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = oo7Var.s;
                qo7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new co7(qo7Var, (byte) 1));
                break;
        }
    }
}
