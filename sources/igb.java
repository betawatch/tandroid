// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class igb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jgb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ igb(jgb jgbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = jgbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    jgbVar.l(ri3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                jgbVar.g(ri3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
