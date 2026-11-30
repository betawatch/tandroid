// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ bp7 c;

    public /* synthetic */ mo7(ep7 ep7Var, bp7 bp7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = bp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bp7 bp7Var = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.J0(bp7Var);
                break;
            default:
                bp7Var.t = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = bp7Var.s;
                ep7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new lo7(ep7Var, (byte) 1));
                break;
        }
    }
}
