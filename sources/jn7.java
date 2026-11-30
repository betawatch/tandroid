// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn7 b;
    public final /* synthetic */ wn7 c;

    public /* synthetic */ jn7(zn7 zn7Var, wn7 wn7Var, byte b) {
        this.a = b;
        this.b = zn7Var;
        this.c = wn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wn7 wn7Var = this.c;
        zn7 zn7Var = this.b;
        switch (b) {
            case 0:
                zn7Var.C0(wn7Var);
                break;
            default:
                wn7Var.t = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = wn7Var.s;
                zn7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new in7(zn7Var, (byte) 1));
                break;
        }
    }
}
