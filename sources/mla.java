// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mla implements nd, nj7 {
    public final /* synthetic */ uoa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ mla(uoa uoaVar, TL_stories.StoryItem storyItem) {
        this.a = uoaVar;
        this.b = storyItem;
    }

    @Override // nj7
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        uoa uoaVar = this.a;
        e eVar = uoaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, uoaVar.m1);
        c41.b0(eVar).Q(R.raw.ic_delete, 36, qf6.G(1, "StoriesDeleted", new Object[0])).j();
        uoaVar.F(false);
    }
}
