// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
