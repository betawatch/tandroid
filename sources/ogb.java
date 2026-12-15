// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ogb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pgb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ ogb(pgb pgbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = pgbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        pgb pgbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    pgbVar.l(si3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                pgbVar.g(si3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
