// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class adc implements w46, v46 {
    public final /* synthetic */ ndc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ ldc c;

    public /* synthetic */ adc(ndc ndcVar, TL_stories.StoryItem storyItem, ldc ldcVar) {
        this.a = ndcVar;
        this.b = storyItem;
        this.c = ldcVar;
    }

    @Override // w46
    public final void a(String str) {
        bm.f3(new x0b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // v46
    public final void l(Exception exc) {
        bm.f3(new izb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 7));
    }
}
