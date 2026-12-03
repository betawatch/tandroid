// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class hcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ icb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ hcb(icb icbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = icbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    icbVar.l(vh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                icbVar.g(vh3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
