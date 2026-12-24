// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ca9 implements yl3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ u89 c;

    public ca9(u89 u89Var, e eVar, Context context) {
        this.c = u89Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // yl3
    public final void k(cm3 cm3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().R1().J(cm3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), cm3Var.getDialogId(), new cqb(this.c));
        }
    }

    @Override // yl3
    public final boolean l() {
        return true;
    }

    @Override // yl3
    public final void r() {
        e eVar = this.a;
        upb R1 = eVar.getMessagesController().R1();
        ArrayList arrayList = R1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = R1.D(0, km3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = km3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || R1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new cqb(this.c), false);
    }

    @Override // yl3
    public final void o(cm3 cm3Var) {
    }

    @Override // yl3
    public final void u(cm3 cm3Var) {
    }

    @Override // yl3
    public final void v(cm3 cm3Var) {
    }
}
