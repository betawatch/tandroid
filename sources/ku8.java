// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ku8 implements bg3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ht8 c;

    public ku8(ht8 ht8Var, e eVar, Context context) {
        this.c = ht8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // bg3
    public final void k(fg3 fg3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().S1().J(fg3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), fg3Var.getDialogId(), new w3b(this.c));
        }
    }

    @Override // bg3
    public final boolean l() {
        return true;
    }

    @Override // bg3
    public final void r() {
        e eVar = this.a;
        o3b S1 = eVar.getMessagesController().S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, pth.n(((nmc) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = pth.n(((nmc) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new w3b(this.c), false);
    }

    @Override // bg3
    public final void n(fg3 fg3Var) {
    }

    @Override // bg3
    public final void u(fg3 fg3Var) {
    }

    @Override // bg3
    public final void v(fg3 fg3Var) {
    }
}
