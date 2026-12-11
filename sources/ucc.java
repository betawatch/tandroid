// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ucc implements t46, s46 {
    public final /* synthetic */ hdc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ fdc c;

    public /* synthetic */ ucc(hdc hdcVar, TL_stories.StoryItem storyItem, fdc fdcVar) {
        this.a = hdcVar;
        this.b = storyItem;
        this.c = fdcVar;
    }

    @Override // t46
    public final void a(String str) {
        am.f3(new p0b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 17));
    }

    @Override // s46
    public final void r(Exception exc) {
        am.f3(new ezb(this.a, this.b, this.c, (byte) 8));
    }
}
