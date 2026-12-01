// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class kx8 implements pg3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ fw8 c;

    public kx8(fw8 fw8Var, e eVar, Context context) {
        this.c = fw8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // pg3
    public final void k(tg3 tg3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(tg3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), tg3Var.getDialogId(), new mbb(this.c));
        }
    }

    @Override // pg3
    public final boolean m() {
        return true;
    }

    @Override // pg3
    public final void r() {
        e eVar = this.a;
        ebb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, bh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = bh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new mbb(this.c), false);
    }

    @Override // pg3
    public final void o(tg3 tg3Var) {
    }

    @Override // pg3
    public final void u(tg3 tg3Var) {
    }

    @Override // pg3
    public final void w(tg3 tg3Var) {
    }
}
