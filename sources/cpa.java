// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cpa implements vd, ul7 {
    public final /* synthetic */ nsa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ cpa(nsa nsaVar, TL_stories.StoryItem storyItem) {
        this.a = nsaVar;
        this.b = storyItem;
    }

    @Override // ul7
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        nsa nsaVar = this.a;
        e eVar = nsaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, nsaVar.m1);
        m41.b0(eVar).Q(R.raw.ic_delete, 36, fi6.G(1, "StoriesDeleted", new Object[0])).j();
        nsaVar.F(false);
    }
}
