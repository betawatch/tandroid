// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j2c extends jv5 {
    public boolean e;
    public final /* synthetic */ k2c f;

    public j2c(k2c k2cVar) {
        this.f = k2cVar;
    }

    @Override // jv5
    public final void a(RecyclerView recyclerView, na9 na9Var) {
        super.a(recyclerView, na9Var);
        na9Var.a.setPressed(false);
    }

    @Override // jv5
    public final int f(RecyclerView recyclerView, na9 na9Var) {
        k2c k2cVar = this.f;
        ArrayList arrayList = k2cVar.b;
        int m = jv5.m(0, 0);
        int b = na9Var.b();
        if (b >= 0 && b < arrayList.size() && ((b2c) arrayList.get(b)).c != null && fd2.y(15, k2cVar.e())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((b2c) arrayList.get(b)).c;
            if (k2cVar.b0.isEmpty()) {
                View view = na9Var.a;
                if ((view instanceof g2c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((g2c) view).setSliding(true);
                    return jv5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return jv5.m(3, 0);
            }
        }
        return m;
    }

    @Override // jv5
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override // jv5
    public final boolean o(RecyclerView recyclerView, na9 na9Var, na9 na9Var2) {
        int b;
        k2c k2cVar = this.f;
        ArrayList arrayList = k2cVar.b;
        if (na9Var.f != na9Var2.f || (b = na9Var2.b()) < 0 || b >= arrayList.size() || ((b2c) arrayList.get(b)).c == null || !((b2c) arrayList.get(b)).c.pinned) {
            return false;
        }
        a2c a2cVar = k2cVar.r;
        int b2 = na9Var.b();
        int b3 = na9Var2.b();
        k2c k2cVar2 = a2cVar.d;
        ArrayList arrayList2 = k2cVar2.b;
        arrayList2.add(b3, (b2c) arrayList2.remove(b2));
        w99 itemAnimator = k2cVar2.O.getItemAnimator();
        x1c x1cVar = k2cVar2.J0;
        if (itemAnimator != x1cVar) {
            k2cVar2.O.setItemAnimator(x1cVar);
        }
        a2cVar.j(b2, b3);
        return true;
    }

    @Override // jv5
    public final void q(na9 na9Var, int i) {
        k2c k2cVar = this.f;
        if (i != 0) {
            k2cVar.O.L0(false);
            na9Var.a.setPressed(true);
            return;
        }
        ArrayList arrayList = k2cVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_forumTopic tL_forumTopic = ((b2c) arrayList.get(i2)).c;
            if (tL_forumTopic != null && tL_forumTopic.pinned) {
                arrayList2.add(Integer.valueOf(tL_forumTopic.id));
            }
        }
        k2cVar.getMessagesController().h4.w(arrayList2, k2cVar.a);
    }

    @Override // jv5
    public final void r(na9 na9Var) {
        if (na9Var != null) {
            g2c g2cVar = (g2c) na9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = g2cVar.O;
            k2c k2cVar = this.f;
            if (tL_forumTopic != null) {
                h1c h1cVar = k2cVar.getMessagesController().h4;
                long j = k2cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = g2cVar.O;
                h1cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            k2cVar.d1 = g2cVar;
            v1c v1cVar = k2cVar.O;
            boolean z = !g2cVar.O.hidden;
            int i = i2c.o3;
            v1cVar.E1(z, g2cVar);
            k2cVar.Y0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = g2cVar.d5;
            if (tL_forumTopic3 != null) {
                g2cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
