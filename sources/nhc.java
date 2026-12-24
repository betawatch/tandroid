// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class nhc implements g66, f66 {
    public final /* synthetic */ bic a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ zhc c;

    public /* synthetic */ nhc(bic bicVar, TL_stories.StoryItem storyItem, zhc zhcVar) {
        this.a = bicVar;
        this.b = storyItem;
        this.c = zhcVar;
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
