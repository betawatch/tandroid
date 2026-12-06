// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class feb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ heb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ feb(heb hebVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = hebVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        heb hebVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    hebVar.l(ai3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                hebVar.g(ai3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
