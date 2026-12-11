// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tna implements ud, xk7 {
    public final /* synthetic */ era a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ tna(era eraVar, TL_stories.StoryItem storyItem) {
        this.a = eraVar;
        this.b = storyItem;
    }

    @Override // xk7
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        era eraVar = this.a;
        e eVar = eraVar.y1;
        eVar.getMessagesController().O1().r(arrayList, eraVar.m1);
        m41.b0(eVar).Q(R.raw.ic_delete, 36, jh6.G(1, "StoriesDeleted", new Object[0])).j();
        eraVar.F(false);
    }
}
