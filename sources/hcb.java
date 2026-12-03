// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    icbVar.l(uh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                icbVar.g(uh3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
