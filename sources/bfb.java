// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class bfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cfb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ bfb(cfb cfbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = cfbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        cfb cfbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    cfbVar.l(gi3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                cfbVar.g(gi3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
