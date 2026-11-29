// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qia implements lh7, fe {
    public final /* synthetic */ zla a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ qia(zla zlaVar, TL_stories.StoryItem storyItem) {
        this.a = zlaVar;
        this.b = storyItem;
    }

    @Override // lh7
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        zla zlaVar = this.a;
        e eVar = zlaVar.y1;
        eVar.getMessagesController().P1().r(arrayList, zlaVar.m1);
        d41.b0(eVar).Q(R.raw.ic_delete, 36, nd6.G(1, "StoriesDeleted", new Object[0])).j();
        zlaVar.E(false);
    }
}
