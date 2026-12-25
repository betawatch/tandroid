// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class loc implements ec6, dc6 {
    public final /* synthetic */ yoc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ woc c;

    public /* synthetic */ loc(yoc yocVar, TL_stories.StoryItem storyItem, woc wocVar) {
        this.a = yocVar;
        this.b = storyItem;
        this.c = wocVar;
    }

    @Override // ec6
    public final void a(String str) {
        cn.g3(new bab(this.a, this.b, str, this.c, (byte) 20));
    }

    @Override // dc6
    public final void j(Exception exc) {
        cn.g3(new gob(this.a, this.b, this.c, (byte) 20));
    }
}
