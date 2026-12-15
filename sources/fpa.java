// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fpa implements vd, xl7 {
    public final /* synthetic */ qsa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ fpa(qsa qsaVar, TL_stories.StoryItem storyItem) {
        this.a = qsaVar;
        this.b = storyItem;
    }

    @Override // xl7
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        qsa qsaVar = this.a;
        e eVar = qsaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, qsaVar.m1);
        m41.b0(eVar).Q(R.raw.ic_delete, 36, hi6.G(1, "StoriesDeleted", new Object[0])).j();
        qsaVar.F(false);
    }
}
