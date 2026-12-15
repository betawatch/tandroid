// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class nec implements p56, o56 {
    public final /* synthetic */ afc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ yec c;

    public /* synthetic */ nec(afc afcVar, TL_stories.StoryItem storyItem, yec yecVar) {
        this.a = afcVar;
        this.b = storyItem;
        this.c = yecVar;
    }

    @Override // p56
    public final void a(String str) {
        bm.f3(new x1b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // o56
    public final void k(Exception exc) {
        bm.f3(new ytb(this.a, this.b, this.c, (byte) 10));
    }
}
