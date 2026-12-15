// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt7 b;
    public final /* synthetic */ ft7 c;

    public /* synthetic */ rs7(jt7 jt7Var, ft7 ft7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
        this.c = ft7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ft7 ft7Var = this.c;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                jt7Var.v1(ft7Var);
                break;
            default:
                jt7Var.getClass();
                ft7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = ft7Var.H;
                jt7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new ns7(jt7Var, (byte) 1));
                break;
        }
    }
}
