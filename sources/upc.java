// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class upc implements hc6, gc6 {
    public final /* synthetic */ hqc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ fqc c;

    public /* synthetic */ upc(hqc hqcVar, TL_stories.StoryItem storyItem, fqc fqcVar) {
        this.a = hqcVar;
        this.b = storyItem;
        this.c = fqcVar;
    }

    @Override // hc6
    public final void a(String str) {
        cn.g3(new bbb(this.a, this.b, str, this.c, (byte) 20));
    }

    @Override // gc6
    public final void j(Exception exc) {
        cn.g3(new fpb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 21));
    }
}
