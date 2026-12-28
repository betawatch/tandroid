// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class goa implements re, vl7 {
    public final /* synthetic */ uqa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ goa(uqa uqaVar, TL_stories.StoryItem storyItem) {
        this.a = uqaVar;
        this.b = storyItem;
    }

    @Override // vl7
    public final void a(String str) {
        this.a.F0(this.b, str);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        uqa uqaVar = this.a;
        e eVar = uqaVar.k1;
        eVar.getMessagesController().S1().r(arrayList, uqaVar.c1);
        u41.b0(eVar).Q(R.raw.ic_delete, 36, ki6.G(1, "StoriesDeleted", new Object[0])).j();
        uqaVar.E(false);
    }
}
