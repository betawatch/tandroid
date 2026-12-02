// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kla implements nj7, md {
    public final /* synthetic */ uoa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ kla(uoa uoaVar, TL_stories.StoryItem storyItem) {
        this.a = uoaVar;
        this.b = storyItem;
    }

    @Override // nj7
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        uoa uoaVar = this.a;
        e eVar = uoaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, uoaVar.m1);
        b41.b0(eVar).Q(R.raw.ic_delete, 36, pf6.G(1, "StoriesDeleted", new Object[0])).j();
        uoaVar.E(false);
    }
}
