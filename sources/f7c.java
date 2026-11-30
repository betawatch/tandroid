// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class f7c implements g06, f06 {
    public final /* synthetic */ r7c a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ p7c c;

    public /* synthetic */ f7c(r7c r7cVar, TL_stories.StoryItem storyItem, p7c p7cVar) {
        this.a = r7cVar;
        this.b = storyItem;
        this.c = p7cVar;
    }

    @Override // g06
    public final void a(String str) {
        gl.d3(new uua((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // f06
    public final void l(Exception exc) {
        gl.d3(new nvb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 5));
    }
}
