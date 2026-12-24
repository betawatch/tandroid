// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fqb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ eqb(fqb fqbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = fqbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        fqb fqbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    fqbVar.l(km3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                fqbVar.g(km3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
