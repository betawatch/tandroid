// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cac extends y06 {
    public boolean e;
    public final /* synthetic */ dac f;

    public cac(dac dacVar) {
        this.f = dacVar;
    }

    @Override // y06
    public final void a(RecyclerView recyclerView, hh9 hh9Var) {
        super.a(recyclerView, hh9Var);
        hh9Var.a.setPressed(false);
    }

    @Override // y06
    public final int f(RecyclerView recyclerView, hh9 hh9Var) {
        dac dacVar = this.f;
        ArrayList arrayList = dacVar.b;
        int m = y06.m(0, 0);
        int b = hh9Var.b();
        if (b >= 0 && b < arrayList.size() && ((w9c) arrayList.get(b)).c != null && bf2.y(15, dacVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((w9c) arrayList.get(b)).c;
            if (dacVar.b0.isEmpty()) {
                View view = hh9Var.a;
                if ((view instanceof aac) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((aac) view).setSliding(true);
                    return y06.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return y06.m(3, 0);
            }
        }
        return m;
    }

    @Override // y06
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override // y06
    public final boolean o(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2) {
        int b;
        dac dacVar = this.f;
        ArrayList arrayList = dacVar.b;
        if (hh9Var.f != hh9Var2.f || (b = hh9Var2.b()) < 0 || b >= arrayList.size() || ((w9c) arrayList.get(b)).c == null || !((w9c) arrayList.get(b)).c.pinned) {
            return false;
        }
        v9c v9cVar = dacVar.r;
        int b2 = hh9Var.b();
        int b3 = hh9Var2.b();
        dac dacVar2 = v9cVar.d;
        ArrayList arrayList2 = dacVar2.b;
        arrayList2.add(b3, (w9c) arrayList2.remove(b2));
        qg9 itemAnimator = dacVar2.O.getItemAnimator();
        s9c s9cVar = dacVar2.J0;
        if (itemAnimator != s9cVar) {
            dacVar2.O.setItemAnimator(s9cVar);
        }
        v9cVar.j(b2, b3);
        return true;
    }

    @Override // y06
    public final void q(hh9 hh9Var, int i) {
        dac dacVar = this.f;
        if (i != 0) {
            dacVar.O.O0(false);
            hh9Var.a.setPressed(true);
            return;
        }
        ArrayList arrayList = dacVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_forumTopic tL_forumTopic = ((w9c) arrayList.get(i2)).c;
            if (tL_forumTopic != null && tL_forumTopic.pinned) {
                arrayList2.add(Integer.valueOf(tL_forumTopic.id));
            }
        }
        dacVar.getMessagesController().j4.w(arrayList2, dacVar.a);
    }

    @Override // y06
    public final void r(hh9 hh9Var) {
        if (hh9Var != null) {
            aac aacVar = (aac) hh9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = aacVar.N;
            dac dacVar = this.f;
            if (tL_forumTopic != null) {
                d9c d9cVar = dacVar.getMessagesController().j4;
                long j = dacVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = aacVar.N;
                d9cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            dacVar.d1 = aacVar;
            q9c q9cVar = dacVar.O;
            boolean z = !aacVar.N.hidden;
            int i = bac.p3;
            q9cVar.I1(z, aacVar);
            dacVar.a1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = aacVar.c5;
            if (tL_forumTopic3 != null) {
                aacVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
