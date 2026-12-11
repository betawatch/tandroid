// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms7 b;
    public final /* synthetic */ is7 c;

    public /* synthetic */ ur7(ms7 ms7Var, is7 is7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
        this.c = is7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        is7 is7Var = this.c;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.w1(is7Var);
                break;
            default:
                ms7Var.getClass();
                is7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = is7Var.H;
                ms7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new qr7(ms7Var, (byte) 1));
                break;
        }
    }
}
