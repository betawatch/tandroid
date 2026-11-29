// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l9b b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ k9b(l9b l9bVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = l9bVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        l9b l9bVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    l9bVar.l(fh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                l9bVar.g(fh3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
