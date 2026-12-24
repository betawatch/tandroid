// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hra implements vd, cn7 {
    public final /* synthetic */ kua a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ hra(kua kuaVar, TL_stories.StoryItem storyItem) {
        this.a = kuaVar;
        this.b = storyItem;
    }

    @Override // cn7
    public final void a(String str) {
        this.a.E0(this.b, str);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        kua kuaVar = this.a;
        e eVar = kuaVar.h1;
        eVar.getMessagesController().Q1().r(arrayList, kuaVar.Z0);
        j41.b0(eVar).Q(R.raw.ic_delete, 36, wi6.G(1, "StoriesDeleted", new Object[0])).j();
        kuaVar.E(false);
    }
}
