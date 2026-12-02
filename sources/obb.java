// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class obb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qbb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ obb(qbb qbbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = qbbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        qbb qbbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    qbbVar.l(bh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                qbbVar.g(bh3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
