// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hxa implements wd, qr7 {
    public final /* synthetic */ m0b a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ hxa(m0b m0bVar, TL_stories.StoryItem storyItem) {
        this.a = m0bVar;
        this.b = storyItem;
    }

    @Override // qr7
    public final void a(String str) {
        this.a.D0(this.b, str);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        m0b m0bVar = this.a;
        e eVar = m0bVar.i1;
        eVar.getMessagesController().O1().r(arrayList, m0bVar.a1);
        d51.b0(eVar).Q(R.raw.ic_delete, 36, on6.G(1, "StoriesDeleted", new Object[0])).j();
        m0bVar.E(false);
    }
}
