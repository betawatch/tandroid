// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class us7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt7 b;
    public final /* synthetic */ it7 c;

    public /* synthetic */ us7(mt7 mt7Var, it7 it7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
        this.c = it7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        it7 it7Var = this.c;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.v1(it7Var);
                break;
            default:
                mt7Var.getClass();
                it7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = it7Var.H;
                mt7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new qs7(mt7Var, (byte) 1));
                break;
        }
    }
}
