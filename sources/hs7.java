// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs7 b;
    public final /* synthetic */ vs7 c;

    public /* synthetic */ hs7(zs7 zs7Var, vs7 vs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
        this.c = vs7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vs7 vs7Var = this.c;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.u1(vs7Var);
                break;
            default:
                zs7Var.getClass();
                vs7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = vs7Var.H;
                zs7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new ds7(zs7Var, (byte) 1));
                break;
        }
    }
}
