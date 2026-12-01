// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jx8 implements pg3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ew8 c;

    public jx8(ew8 ew8Var, e eVar, Context context) {
        this.c = ew8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // pg3
    public final void k(tg3 tg3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(tg3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), tg3Var.getDialogId(), new lbb(this.c));
        }
    }

    @Override // pg3
    public final boolean m() {
        return true;
    }

    @Override // pg3
    public final void r() {
        e eVar = this.a;
        dbb O1 = eVar.getMessagesController().O1();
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
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new lbb(this.c), false);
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
