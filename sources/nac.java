// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class nac implements c36, b36 {
    public final /* synthetic */ zac a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ xac c;

    public /* synthetic */ nac(zac zacVar, TL_stories.StoryItem storyItem, xac xacVar) {
        this.a = zacVar;
        this.b = storyItem;
        this.c = xacVar;
    }

    @Override // c36
    public final void a(String str) {
        pl.e3(new aya((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // b36
    public final void l(Exception exc) {
        pl.e3(new tyb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 5));
    }
}
