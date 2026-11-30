// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d9b b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ c9b(d9b d9bVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = d9bVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        d9b d9bVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    d9bVar.l(fg3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                d9bVar.g(fg3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
