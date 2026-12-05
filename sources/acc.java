// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class acc implements l36, k36 {
    public final /* synthetic */ ncc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ lcc c;

    public /* synthetic */ acc(ncc nccVar, TL_stories.StoryItem storyItem, lcc lccVar) {
        this.a = nccVar;
        this.b = storyItem;
        this.c = lccVar;
    }

    @Override // l36
    public final void a(String str) {
        pl.e3(new qza((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // k36
    public final void l(Exception exc) {
        pl.e3(new hyb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 7));
    }
}
