// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class fpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gpb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ fpb(gpb gpbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = gpbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        gpb gpbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    gpbVar.l(im3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                gpbVar.g(im3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
