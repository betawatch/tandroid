// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jib b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ iib(jib jibVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = jibVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        jib jibVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    jibVar.l(qi3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                jibVar.g(qi3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
