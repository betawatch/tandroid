// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
