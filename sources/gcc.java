// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class gcc implements q36, p36 {
    public final /* synthetic */ tcc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ rcc c;

    public /* synthetic */ gcc(tcc tccVar, TL_stories.StoryItem storyItem, rcc rccVar) {
        this.a = tccVar;
        this.b = storyItem;
        this.c = rccVar;
    }

    @Override // q36
    public final void a(String str) {
        ul.e3(new zza((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // p36
    public final void n(Exception exc) {
        ul.e3(new oyb((Object) this.a, (Object) this.b, (Object) this.c, (byte) 7));
    }
}
