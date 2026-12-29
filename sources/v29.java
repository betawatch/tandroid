// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v29 implements ui3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ p19 c;

    public v29(p19 p19Var, e eVar, Context context) {
        this.c = p19Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // ui3
    public final void k(yi3 yi3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().S1().J(yi3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), yi3Var.getDialogId(), new fgb(this.c));
        }
    }

    @Override // ui3
    public final boolean l() {
        return true;
    }

    @Override // ui3
    public final void r() {
        e eVar = this.a;
        xfb S1 = eVar.getMessagesController().S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, gj3.n(((flc) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gj3.n(((flc) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new fgb(this.c), false);
    }

    @Override // ui3
    public final void o(yi3 yi3Var) {
    }

    @Override // ui3
    public final void u(yi3 yi3Var) {
    }

    @Override // ui3
    public final void v(yi3 yi3Var) {
    }
}
