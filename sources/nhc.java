// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class nhc implements g66, f66 {
    public final /* synthetic */ aic a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ yhc c;

    public /* synthetic */ nhc(aic aicVar, TL_stories.StoryItem storyItem, yhc yhcVar) {
        this.a = aicVar;
        this.b = storyItem;
        this.c = yhcVar;
    }

    @Override // g66
    public final void a(String str) {
        bm.g3(new x3b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 19));
    }

    @Override // f66
    public final void l(Exception exc) {
        bm.g3(new djb(this.a, this.b, this.c, (byte) 18));
    }
}
