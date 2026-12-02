// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
