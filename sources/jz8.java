// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jz8 implements ih3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ cy8 c;

    public jz8(cy8 cy8Var, e eVar, Context context) {
        this.c = cy8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // ih3
    public final void k(mh3 mh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(mh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), mh3Var.getDialogId(), new udb(this.c));
        }
    }

    @Override // ih3
    public final boolean l() {
        return true;
    }

    @Override // ih3
    public final void r() {
        e eVar = this.a;
        mdb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, uh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = uh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new udb(this.c), false);
    }

    @Override // ih3
    public final void o(mh3 mh3Var) {
    }

    @Override // ih3
    public final void u(mh3 mh3Var) {
    }

    @Override // ih3
    public final void v(mh3 mh3Var) {
    }
}
