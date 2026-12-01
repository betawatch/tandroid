// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ obb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ nbb(obb obbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = obbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        obb obbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    obbVar.l(bh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                obbVar.g(bh3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
