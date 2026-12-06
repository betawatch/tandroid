// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fna implements td, ek7 {
    public final /* synthetic */ oqa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ fna(oqa oqaVar, TL_stories.StoryItem storyItem) {
        this.a = oqaVar;
        this.b = storyItem;
    }

    @Override // ek7
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        oqa oqaVar = this.a;
        e eVar = oqaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, oqaVar.m1);
        h41.b0(eVar).Q(R.raw.ic_delete, 36, fg6.G(1, "StoriesDeleted", new Object[0])).j();
        oqaVar.F(false);
    }
}
