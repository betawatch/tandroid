// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qxa implements ve, ks7 {
    public final /* synthetic */ t0b a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ qxa(t0b t0bVar, TL_stories.StoryItem storyItem) {
        this.a = t0bVar;
        this.b = storyItem;
    }

    @Override // ks7
    public final void a(String str) {
        this.a.E0(this.b, str);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        t0b t0bVar = this.a;
        e eVar = t0bVar.k1;
        eVar.getMessagesController().S1().r(arrayList, t0bVar.c1);
        w51.b0(eVar).Q(R.raw.ic_delete, 36, oo6.G(1, "StoriesDeleted", new Object[0])).j();
        t0bVar.E(false);
    }
}
