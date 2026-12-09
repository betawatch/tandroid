// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aoa implements vd, kl7 {
    public final /* synthetic */ kra a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ aoa(kra kraVar, TL_stories.StoryItem storyItem) {
        this.a = kraVar;
        this.b = storyItem;
    }

    @Override // kl7
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        kra kraVar = this.a;
        e eVar = kraVar.y1;
        eVar.getMessagesController().O1().r(arrayList, kraVar.m1);
        m41.b0(eVar).Q(R.raw.ic_delete, 36, kh6.G(1, "StoriesDeleted", new Object[0])).j();
        kraVar.F(false);
    }
}
