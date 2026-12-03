// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class cy8 implements jh3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ww8 c;

    public cy8(ww8 ww8Var, e eVar, Context context) {
        this.c = ww8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // jh3
    public final void k(nh3 nh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(nh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), nh3Var.getDialogId(), new fcb(this.c));
        }
    }

    @Override // jh3
    public final boolean l() {
        return true;
    }

    @Override // jh3
    public final void r() {
        e eVar = this.a;
        xbb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, vh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = vh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new fcb(this.c), false);
    }

    @Override // jh3
    public final void o(nh3 nh3Var) {
    }

    @Override // jh3
    public final void u(nh3 nh3Var) {
    }

    @Override // jh3
    public final void v(nh3 nh3Var) {
    }
}
