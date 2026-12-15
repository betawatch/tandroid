// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t19 implements fi3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ l09 c;

    public t19(l09 l09Var, e eVar, Context context) {
        this.c = l09Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // fi3
    public final void k(ji3 ji3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(ji3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ji3Var.getDialogId(), new ggb(this.c));
        }
    }

    @Override // fi3
    public final boolean l() {
        return true;
    }

    @Override // fi3
    public final void r() {
        e eVar = this.a;
        yfb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, ri3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = ri3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new ggb(this.c), false);
    }

    @Override // fi3
    public final void o(ji3 ji3Var) {
    }

    @Override // fi3
    public final void u(ji3 ji3Var) {
    }

    @Override // fi3
    public final void v(ji3 ji3Var) {
    }
}
