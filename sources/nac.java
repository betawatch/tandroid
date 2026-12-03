// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class nac implements b36, a36 {
    public final /* synthetic */ zac a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ xac c;

    public /* synthetic */ nac(zac zacVar, TL_stories.StoryItem storyItem, xac xacVar) {
        this.a = zacVar;
        this.b = storyItem;
        this.c = xacVar;
    }

    @Override // b36
    public final void a(String str) {
        ol.d3(new aya((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // a36
    public final void l(Exception exc) {
        ol.d3(new uyb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 5));
    }
}
