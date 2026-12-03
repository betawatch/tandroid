// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class gcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hcb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ gcb(hcb hcbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = hcbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        hcb hcbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    hcbVar.l(uh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                hcbVar.g(uh3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
