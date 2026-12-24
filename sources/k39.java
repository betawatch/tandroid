// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class k39 implements ei3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ d29 c;

    public k39(d29 d29Var, e eVar, Context context) {
        this.c = d29Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // ei3
    public final void k(ii3 ii3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().Q1().J(ii3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ii3Var.getDialogId(), new gib(this.c));
        }
    }

    @Override // ei3
    public final boolean l() {
        return true;
    }

    @Override // ei3
    public final void r() {
        e eVar = this.a;
        yhb Q1 = eVar.getMessagesController().Q1();
        ArrayList arrayList = Q1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = Q1.D(0, qi3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = qi3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || Q1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new gib(this.c), false);
    }

    @Override // ei3
    public final void o(ii3 ii3Var) {
    }

    @Override // ei3
    public final void u(ii3 ii3Var) {
    }

    @Override // ei3
    public final void v(ii3 ii3Var) {
    }
}
