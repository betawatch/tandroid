// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b19 implements uh3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ tz8 c;

    public b19(tz8 tz8Var, e eVar, Context context) {
        this.c = tz8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // uh3
    public final void k(yh3 yh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(yh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), yh3Var.getDialogId(), new zeb(this.c));
        }
    }

    @Override // uh3
    public final boolean l() {
        return true;
    }

    @Override // uh3
    public final void r() {
        e eVar = this.a;
        reb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, gi3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gi3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new zeb(this.c), false);
    }

    @Override // uh3
    public final void o(yh3 yh3Var) {
    }

    @Override // uh3
    public final void v(yh3 yh3Var) {
    }

    @Override // uh3
    public final void w(yh3 yh3Var) {
    }
}
