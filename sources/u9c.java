// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
