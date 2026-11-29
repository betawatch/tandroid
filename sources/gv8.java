// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gv8 implements tg3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bu8 c;

    public gv8(bu8 bu8Var, e eVar, Context context) {
        this.c = bu8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // tg3
    public final void k(xg3 xg3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().P1().J(xg3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), xg3Var.getDialogId(), new i9b(this.c));
        }
    }

    @Override // tg3
    public final boolean m() {
        return true;
    }

    @Override // tg3
    public final void r() {
        e eVar = this.a;
        z8b P1 = eVar.getMessagesController().P1();
        ArrayList arrayList = P1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = P1.D(0, fh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = fh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || P1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new i9b(this.c), false);
    }

    @Override // tg3
    public final void o(xg3 xg3Var) {
    }

    @Override // tg3
    public final void u(xg3 xg3Var) {
    }

    @Override // tg3
    public final void v(xg3 xg3Var) {
    }
}
