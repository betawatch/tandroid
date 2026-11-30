// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m8c implements j16, i16 {
    public final /* synthetic */ y8c a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ w8c c;

    public /* synthetic */ m8c(y8c y8cVar, TL_stories.StoryItem storyItem, w8c w8cVar) {
        this.a = y8cVar;
        this.b = storyItem;
        this.c = w8cVar;
    }

    @Override // j16
    public final void a(String str) {
        hl.d3(new cwa((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // i16
    public final void n(Exception exc) {
        hl.d3(new twb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 5));
    }
}
