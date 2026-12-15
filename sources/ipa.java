// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ipa implements vd, am7 {
    public final /* synthetic */ tsa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ ipa(tsa tsaVar, TL_stories.StoryItem storyItem) {
        this.a = tsaVar;
        this.b = storyItem;
    }

    @Override // am7
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        tsa tsaVar = this.a;
        e eVar = tsaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, tsaVar.m1);
        m41.b0(eVar).Q(R.raw.ic_delete, 36, ki6.G(1, "StoriesDeleted", new Object[0])).j();
        tsaVar.F(false);
    }
}
