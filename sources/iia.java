// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iia implements pg7, ed {
    public final /* synthetic */ sla a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ iia(sla slaVar, TL_stories.StoryItem storyItem) {
        this.a = slaVar;
        this.b = storyItem;
    }

    @Override // pg7
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        sla slaVar = this.a;
        e eVar = slaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, slaVar.m1);
        e31.b0(eVar).Q(R.raw.ic_delete, 36, sc6.G(1, "StoriesDeleted", new Object[0])).j();
        slaVar.E(false);
    }
}
