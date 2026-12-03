// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jla implements mj7, md {
    public final /* synthetic */ toa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ jla(toa toaVar, TL_stories.StoryItem storyItem) {
        this.a = toaVar;
        this.b = storyItem;
    }

    @Override // mj7
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        toa toaVar = this.a;
        e eVar = toaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, toaVar.m1);
        b41.b0(eVar).Q(R.raw.ic_delete, 36, of6.G(1, "StoriesDeleted", new Object[0])).j();
        toaVar.E(false);
    }
}
