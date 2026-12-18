// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class onc implements za6, ya6 {
    public final /* synthetic */ boc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ znc c;

    public /* synthetic */ onc(boc bocVar, TL_stories.StoryItem storyItem, znc zncVar) {
        this.a = bocVar;
        this.b = storyItem;
        this.c = zncVar;
    }

    @Override // za6
    public final void a(String str) {
        cm.f3(new r9b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 19));
    }

    @Override // ya6
    public final void j(Exception exc) {
        cm.f3(new hsb(this.a, this.b, this.c, (byte) 14));
    }
}
