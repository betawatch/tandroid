// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class m7e implements xb6, wb6 {
    public final /* synthetic */ z7e a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ x7e c;

    public /* synthetic */ m7e(z7e z7eVar, TL_stories.StoryItem storyItem, x7e x7eVar) {
        this.a = z7eVar;
        this.b = storyItem;
        this.c = x7eVar;
    }

    @Override // xb6
    public final void a(String str) {
        an.h3(new nab((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 19));
    }

    @Override // wb6
    public final void n(Exception exc) {
        an.h3(new znb(this.a, this.b, this.c, (byte) 20));
    }
}
