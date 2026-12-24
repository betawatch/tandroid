// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rcc extends j16 {
    public boolean e;
    public final /* synthetic */ scc f;

    public rcc(scc sccVar) {
        this.f = sccVar;
    }

    @Override // j16
    public final void a(RecyclerView recyclerView, cj9 cj9Var) {
        super.a(recyclerView, cj9Var);
        cj9Var.a.setPressed(false);
    }

    @Override // j16
    public final int f(RecyclerView recyclerView, cj9 cj9Var) {
        scc sccVar = this.f;
        ArrayList arrayList = sccVar.b;
        int m = j16.m(0, 0);
        int b = cj9Var.b();
        if (b >= 0 && b < arrayList.size() && ((lcc) arrayList.get(b)).c != null && bf2.y(15, sccVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((lcc) arrayList.get(b)).c;
            if (sccVar.b0.isEmpty()) {
                View view = cj9Var.a;
                if ((view instanceof pcc) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((pcc) view).setSliding(true);
                    return j16.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return j16.m(3, 0);
            }
        }
        return m;
    }

    @Override // j16
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override // j16
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        int b;
        scc sccVar = this.f;
        ArrayList arrayList = sccVar.b;
        if (cj9Var.f != cj9Var2.f || (b = cj9Var2.b()) < 0 || b >= arrayList.size() || ((lcc) arrayList.get(b)).c == null || !((lcc) arrayList.get(b)).c.pinned) {
            return false;
        }
        kcc kccVar = sccVar.r;
        int b2 = cj9Var.b();
        int b3 = cj9Var2.b();
        scc sccVar2 = kccVar.d;
        ArrayList arrayList2 = sccVar2.b;
        arrayList2.add(b3, (lcc) arrayList2.remove(b2));
        li9 itemAnimator = sccVar2.O.getItemAnimator();
        hcc hccVar = sccVar2.J0;
        if (itemAnimator != hccVar) {
            sccVar2.O.setItemAnimator(hccVar);
        }
        kccVar.j(b2, b3);
        return true;
    }

    @Override // j16
    public final void q(cj9 cj9Var, int i) {
        scc sccVar = this.f;
        if (i != 0) {
            sccVar.O.P0(false);
            cj9Var.a.setPressed(true);
            return;
        }
        ArrayList arrayList = sccVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_forumTopic tL_forumTopic = ((lcc) arrayList.get(i2)).c;
            if (tL_forumTopic != null && tL_forumTopic.pinned) {
                arrayList2.add(Integer.valueOf(tL_forumTopic.id));
            }
        }
        sccVar.getMessagesController().j4.x(arrayList2, sccVar.a);
    }

    @Override // j16
    public final void r(cj9 cj9Var) {
        if (cj9Var != null) {
            pcc pccVar = (pcc) cj9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = pccVar.N;
            scc sccVar = this.f;
            if (tL_forumTopic != null) {
                sbc sbcVar = sccVar.getMessagesController().j4;
                long j = sccVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = pccVar.N;
                sbcVar.B(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            sccVar.d1 = pccVar;
            fcc fccVar = sccVar.O;
            boolean z = !pccVar.N.hidden;
            int i = qcc.o3;
            fccVar.J1(z, pccVar);
            sccVar.a1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = pccVar.c5;
            if (tL_forumTopic3 != null) {
                pccVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
