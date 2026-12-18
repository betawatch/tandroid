// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gob b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ fob(gob gobVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = gobVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        gob gobVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    gobVar.l(gl3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                gobVar.g(gl3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
