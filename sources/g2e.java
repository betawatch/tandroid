// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g2e extends z66 {
    public boolean e;
    public final /* synthetic */ h2e f;

    public g2e(h2e h2eVar) {
        this.f = h2eVar;
    }

    @Override // z66
    public final void a(RecyclerView recyclerView, qo9 qo9Var) {
        super.a(recyclerView, qo9Var);
        qo9Var.a.setPressed(false);
    }

    @Override // z66
    public final int f(RecyclerView recyclerView, qo9 qo9Var) {
        h2e h2eVar = this.f;
        ArrayList arrayList = h2eVar.b;
        int m = z66.m(0, 0);
        int b = qo9Var.b();
        if (b >= 0 && b < arrayList.size() && ((a2e) arrayList.get(b)).c != null && xg2.y(15, h2eVar.e())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((a2e) arrayList.get(b)).c;
            if (h2eVar.e0.isEmpty()) {
                View view = qo9Var.a;
                if ((view instanceof e2e) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((e2e) view).setSliding(true);
                    return z66.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return z66.m(3, 0);
            }
        }
        return m;
    }

    @Override // z66
    public final boolean l() {
        return !this.f.e0.isEmpty();
    }

    @Override // z66
    public final boolean o(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2) {
        int b;
        h2e h2eVar = this.f;
        ArrayList arrayList = h2eVar.b;
        if (qo9Var.f != qo9Var2.f || (b = qo9Var2.b()) < 0 || b >= arrayList.size() || ((a2e) arrayList.get(b)).c == null || !((a2e) arrayList.get(b)).c.pinned) {
            return false;
        }
        z1e z1eVar = h2eVar.r;
        int b2 = qo9Var.b();
        int b3 = qo9Var2.b();
        h2e h2eVar2 = z1eVar.d;
        ArrayList arrayList2 = h2eVar2.b;
        arrayList2.add(b3, (a2e) arrayList2.remove(b2));
        zn9 itemAnimator = h2eVar2.R.getItemAnimator();
        w1e w1eVar = h2eVar2.M0;
        if (itemAnimator != w1eVar) {
            h2eVar2.R.setItemAnimator(w1eVar);
        }
        z1eVar.j(b2, b3);
        return true;
    }

    @Override // z66
    public final void q(qo9 qo9Var, int i) {
        h2e h2eVar = this.f;
        if (i != 0) {
            h2eVar.R.P0(false);
            qo9Var.a.setPressed(true);
            return;
        }
        ArrayList arrayList = h2eVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_forumTopic tL_forumTopic = ((a2e) arrayList.get(i2)).c;
            if (tL_forumTopic != null && tL_forumTopic.pinned) {
                arrayList2.add(Integer.valueOf(tL_forumTopic.id));
            }
        }
        h2eVar.getMessagesController().m4.x(arrayList2, h2eVar.a);
    }

    @Override // z66
    public final void r(qo9 qo9Var) {
        if (qo9Var != null) {
            e2e e2eVar = (e2e) qo9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = e2eVar.Q;
            h2e h2eVar = this.f;
            if (tL_forumTopic != null) {
                h1e h1eVar = h2eVar.getMessagesController().m4;
                long j = h2eVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = e2eVar.Q;
                h1eVar.B(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            h2eVar.g1 = e2eVar;
            u1e u1eVar = h2eVar.R;
            boolean z = !e2eVar.Q.hidden;
            int i = f2e.r3;
            u1eVar.K1(z, e2eVar);
            h2eVar.h1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = e2eVar.g5;
            if (tL_forumTopic3 != null) {
                e2eVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
