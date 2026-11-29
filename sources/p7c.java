// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class p7c implements b16, a16 {
    public final /* synthetic */ b8c a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ z7c c;

    public /* synthetic */ p7c(b8c b8cVar, TL_stories.StoryItem storyItem, z7c z7cVar) {
        this.a = b8cVar;
        this.b = storyItem;
        this.c = z7cVar;
    }

    @Override // b16
    public final void a(String str) {
        hm.c3(new gwa((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 17));
    }

    @Override // a16
    public final void n(Exception exc) {
        hm.c3(new kza(this.a, this.b, this.c, (byte) 29));
    }
}
