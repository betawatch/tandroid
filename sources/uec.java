// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class uec implements r56, q56 {
    public final /* synthetic */ hfc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ ffc c;

    public /* synthetic */ uec(hfc hfcVar, TL_stories.StoryItem storyItem, ffc ffcVar) {
        this.a = hfcVar;
        this.b = storyItem;
        this.c = ffcVar;
    }

    @Override // r56
    public final void a(String str) {
        bm.f3(new a2b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // q56
    public final void k(Exception exc) {
        bm.f3(new fub(this.a, this.b, this.c, (byte) 10));
    }
}
