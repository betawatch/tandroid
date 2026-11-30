// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oja implements sh7, fd {
    public final /* synthetic */ yma a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ oja(yma ymaVar, TL_stories.StoryItem storyItem) {
        this.a = ymaVar;
        this.b = storyItem;
    }

    @Override // sh7
    public final void a(String str) {
        this.a.y0(this.b, str);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        yma ymaVar = this.a;
        e eVar = ymaVar.y1;
        eVar.getMessagesController().O1().r(arrayList, ymaVar.m1);
        e31.b0(eVar).Q(R.raw.ic_delete, 36, xd6.G(1, "StoriesDeleted", new Object[0])).j();
        ymaVar.E(false);
    }
}
