// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mgb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ lgb(mgb mgbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = mgbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        mgb mgbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    mgbVar.l(si3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                mgbVar.g(si3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
