// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class u9c implements g26, f26 {
    public final /* synthetic */ gac a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ eac c;

    public /* synthetic */ u9c(gac gacVar, TL_stories.StoryItem storyItem, eac eacVar) {
        this.a = gacVar;
        this.b = storyItem;
        this.c = eacVar;
    }

    @Override // g26
    public final void a(String str) {
        gl.d3(new hxa((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // f26
    public final void l(Exception exc) {
        gl.d3(new byb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 5));
    }
}
