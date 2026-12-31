// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sx8 implements dh3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ nw8 c;

    public sx8(nw8 nw8Var, e eVar, Context context) {
        this.c = nw8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // dh3
    public final void k(hh3 hh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().S1().J(hh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), hh3Var.getDialogId(), new b9b(this.c));
        }
    }

    @Override // dh3
    public final boolean l() {
        return true;
    }

    @Override // dh3
    public final void r() {
        e eVar = this.a;
        t8b S1 = eVar.getMessagesController().S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, nth.n(((qnc) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = nth.n(((qnc) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new b9b(this.c), false);
    }

    @Override // dh3
    public final void o(hh3 hh3Var) {
    }

    @Override // dh3
    public final void u(hh3 hh3Var) {
    }

    @Override // dh3
    public final void v(hh3 hh3Var) {
    }
}
