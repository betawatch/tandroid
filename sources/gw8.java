// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gw8 implements wf3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bv8 c;

    public gw8(bv8 bv8Var, e eVar, Context context) {
        this.c = bv8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // wf3
    public final void k(ag3 ag3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(ag3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ag3Var.getDialogId(), new hab(this.c));
        }
    }

    @Override // wf3
    public final boolean m() {
        return true;
    }

    @Override // wf3
    public final void r() {
        e eVar = this.a;
        z9b O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, ig3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = ig3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new hab(this.c), false);
    }

    @Override // wf3
    public final void o(ag3 ag3Var) {
    }

    @Override // wf3
    public final void u(ag3 ag3Var) {
    }

    @Override // wf3
    public final void v(ag3 ag3Var) {
    }
}
