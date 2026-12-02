// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uka implements ti7, ed {
    public final /* synthetic */ foa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ uka(foa foaVar, TL_stories.StoryItem storyItem) {
        this.a = foaVar;
        this.b = storyItem;
    }

    @Override // ti7
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        foa foaVar = this.a;
        e eVar = foaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, foaVar.m1);
        p31.b0(eVar).Q(R.raw.ic_delete, 36, ue6.G(1, "StoriesDeleted", new Object[0])).j();
        foaVar.E(false);
    }
}
