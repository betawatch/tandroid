// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tma implements nd, yj7 {
    public final /* synthetic */ bqa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ tma(bqa bqaVar, TL_stories.StoryItem storyItem) {
        this.a = bqaVar;
        this.b = storyItem;
    }

    @Override // yj7
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        bqa bqaVar = this.a;
        e eVar = bqaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, bqaVar.m1);
        c41.b0(eVar).Q(R.raw.ic_delete, 36, ag6.G(1, "StoriesDeleted", new Object[0])).j();
        bqaVar.F(false);
    }
}
