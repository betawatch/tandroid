// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tka implements ti7, ed {
    public final /* synthetic */ eoa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ tka(eoa eoaVar, TL_stories.StoryItem storyItem) {
        this.a = eoaVar;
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
        eoa eoaVar = this.a;
        e eVar = eoaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, eoaVar.m1);
        p31.b0(eVar).Q(R.raw.ic_delete, 36, ve6.G(1, "StoriesDeleted", new Object[0])).j();
        eoaVar.E(false);
    }
}
