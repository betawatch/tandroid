// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ mgb(ngb ngbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = ngbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        ngb ngbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    ngbVar.l(si3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                ngbVar.g(si3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
