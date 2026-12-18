// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r89 implements uk3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ i79 c;

    public r89(i79 i79Var, e eVar, Context context) {
        this.c = i79Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // uk3
    public final void k(yk3 yk3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(yk3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), yk3Var.getDialogId(), new dob(this.c));
        }
    }

    @Override // uk3
    public final boolean l() {
        return true;
    }

    @Override // uk3
    public final void r() {
        e eVar = this.a;
        vnb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, gl3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gl3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new dob(this.c), false);
    }

    @Override // uk3
    public final void o(yk3 yk3Var) {
    }

    @Override // uk3
    public final void u(yk3 yk3Var) {
    }

    @Override // uk3
    public final void v(yk3 yk3Var) {
    }
}
