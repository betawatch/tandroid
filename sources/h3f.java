// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class h3f implements d66, c66 {
    public final /* synthetic */ x3f a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ v3f c;

    public /* synthetic */ h3f(x3f x3fVar, TL_stories.StoryItem storyItem, v3f v3fVar) {
        this.a = x3fVar;
        this.b = storyItem;
        this.c = v3fVar;
    }

    @Override // d66
    public final void a(String str) {
        nm.h3(new p1b(this.a, this.b, str, this.c, (byte) 20));
    }

    @Override // c66
    public final void l(Exception exc) {
        nm.h3(new bfb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 22));
    }
}
