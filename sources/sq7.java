// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr7 b;
    public final /* synthetic */ hr7 c;

    public /* synthetic */ sq7(lr7 lr7Var, hr7 hr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
        this.c = hr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hr7 hr7Var = this.c;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.o1(hr7Var);
                break;
            default:
                lr7Var.getClass();
                hr7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = hr7Var.H;
                lr7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new oq7(lr7Var, (byte) 1));
                break;
        }
    }
}
