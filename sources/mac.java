// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class mac implements a36, z26 {
    public final /* synthetic */ yac a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ wac c;

    public /* synthetic */ mac(yac yacVar, TL_stories.StoryItem storyItem, wac wacVar) {
        this.a = yacVar;
        this.b = storyItem;
        this.c = wacVar;
    }

    @Override // a36
    public final void a(String str) {
        ol.d3(new zxa((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // z26
    public final void l(Exception exc) {
        ol.d3(new tyb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 5));
    }
}
