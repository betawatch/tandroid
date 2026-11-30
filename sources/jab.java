// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kab b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ jab(kab kabVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = kabVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        kab kabVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    kabVar.l(ig3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                kabVar.g(ig3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
