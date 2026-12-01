// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class r9c implements h26, g26 {
    public final /* synthetic */ dac a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ bac c;

    public /* synthetic */ r9c(dac dacVar, TL_stories.StoryItem storyItem, bac bacVar) {
        this.a = dacVar;
        this.b = storyItem;
        this.c = bacVar;
    }

    @Override // h26
    public final void a(String str) {
        gl.d3(new gxa((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // g26
    public final void o(Exception exc) {
        gl.d3(new jyb(this.a, this.b, this.c, (byte) 4));
    }
}
