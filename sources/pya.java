// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pya implements ve, ys7 {
    public final /* synthetic */ s1b a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ pya(s1b s1bVar, TL_stories.StoryItem storyItem) {
        this.a = s1bVar;
        this.b = storyItem;
    }

    @Override // ys7
    public final void a(String str) {
        this.a.E0(this.b, str);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        s1b s1bVar = this.a;
        e eVar = s1bVar.k1;
        eVar.getMessagesController().S1().r(arrayList, s1bVar.c1);
        x51.b0(eVar).Q(R.raw.ic_delete, 36, qo6.G(1, "StoriesDeleted", new Object[0])).j();
        s1bVar.E(false);
    }
}
