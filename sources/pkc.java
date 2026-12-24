// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pkc extends j76 {
    public boolean e;
    public final /* synthetic */ qkc f;

    public pkc(qkc qkcVar) {
        this.f = qkcVar;
    }

    @Override // j76
    public final void a(RecyclerView recyclerView, vp9 vp9Var) {
        super.a(recyclerView, vp9Var);
        vp9Var.a.setPressed(false);
    }

    @Override // j76
    public final int f(RecyclerView recyclerView, vp9 vp9Var) {
        qkc qkcVar = this.f;
        ArrayList arrayList = qkcVar.b;
        int m = j76.m(0, 0);
        int b = vp9Var.b();
        if (b >= 0 && b < arrayList.size() && ((jkc) arrayList.get(b)).c != null && hh2.y(15, qkcVar.e())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((jkc) arrayList.get(b)).c;
            if (qkcVar.e0.isEmpty()) {
                View view = vp9Var.a;
                if ((view instanceof nkc) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((nkc) view).setSliding(true);
                    return j76.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return j76.m(3, 0);
            }
        }
        return m;
    }

    @Override // j76
    public final boolean l() {
        return !this.f.e0.isEmpty();
    }

    @Override // j76
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        int b;
        qkc qkcVar = this.f;
        ArrayList arrayList = qkcVar.b;
        if (vp9Var.f != vp9Var2.f || (b = vp9Var2.b()) < 0 || b >= arrayList.size() || ((jkc) arrayList.get(b)).c == null || !((jkc) arrayList.get(b)).c.pinned) {
            return false;
        }
        ikc ikcVar = qkcVar.r;
        int b2 = vp9Var.b();
        int b3 = vp9Var2.b();
        qkc qkcVar2 = ikcVar.d;
        ArrayList arrayList2 = qkcVar2.b;
        arrayList2.add(b3, (jkc) arrayList2.remove(b2));
        ep9 itemAnimator = qkcVar2.R.getItemAnimator();
        fkc fkcVar = qkcVar2.M0;
        if (itemAnimator != fkcVar) {
            qkcVar2.R.setItemAnimator(fkcVar);
        }
        ikcVar.j(b2, b3);
        return true;
    }

    @Override // j76
    public final void q(vp9 vp9Var, int i) {
        qkc qkcVar = this.f;
        if (i != 0) {
            qkcVar.R.P0(false);
            vp9Var.a.setPressed(true);
            return;
        }
        ArrayList arrayList = qkcVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_forumTopic tL_forumTopic = ((jkc) arrayList.get(i2)).c;
            if (tL_forumTopic != null && tL_forumTopic.pinned) {
                arrayList2.add(Integer.valueOf(tL_forumTopic.id));
            }
        }
        qkcVar.getMessagesController().m4.x(arrayList2, qkcVar.a);
    }

    @Override // j76
    public final void r(vp9 vp9Var) {
        if (vp9Var != null) {
            nkc nkcVar = (nkc) vp9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = nkcVar.Q;
            qkc qkcVar = this.f;
            if (tL_forumTopic != null) {
                qjc qjcVar = qkcVar.getMessagesController().m4;
                long j = qkcVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = nkcVar.Q;
                qjcVar.B(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            qkcVar.g1 = nkcVar;
            dkc dkcVar = qkcVar.R;
            boolean z = !nkcVar.Q.hidden;
            int i = okc.r3;
            dkcVar.J1(z, nkcVar);
            qkcVar.h1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = nkcVar.f5;
            if (tL_forumTopic3 != null) {
                nkcVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
