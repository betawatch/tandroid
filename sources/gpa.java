// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gpa implements vd, yl7 {
    public final /* synthetic */ rsa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ gpa(rsa rsaVar, TL_stories.StoryItem storyItem) {
        this.a = rsaVar;
        this.b = storyItem;
    }

    @Override // yl7
    public final void a(String str) {
        this.a.C0(this.b, str);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        rsa rsaVar = this.a;
        e eVar = rsaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, rsaVar.m1);
        m41.b0(eVar).Q(R.raw.ic_delete, 36, ii6.G(1, "StoriesDeleted", new Object[0])).j();
        rsaVar.F(false);
    }
}
