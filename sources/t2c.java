// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t2c extends ew5 {
    public boolean e;
    public final /* synthetic */ u2c f;

    public t2c(u2c u2cVar) {
        this.f = u2cVar;
    }

    @Override // ew5
    public final void a(RecyclerView recyclerView, xa9 xa9Var) {
        super.a(recyclerView, xa9Var);
        xa9Var.a.setPressed(false);
    }

    @Override // ew5
    public final int f(RecyclerView recyclerView, xa9 xa9Var) {
        u2c u2cVar = this.f;
        ArrayList arrayList = u2cVar.b;
        int m = ew5.m(0, 0);
        int b = xa9Var.b();
        if (b >= 0 && b < arrayList.size() && ((m2c) arrayList.get(b)).c != null && de2.y(15, u2cVar.e())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((m2c) arrayList.get(b)).c;
            if (u2cVar.b0.isEmpty()) {
                View view = xa9Var.a;
                if ((view instanceof r2c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((r2c) view).setSliding(true);
                    return ew5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return ew5.m(3, 0);
            }
        }
        return m;
    }

    @Override // ew5
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override // ew5
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        int b;
        u2c u2cVar = this.f;
        ArrayList arrayList = u2cVar.b;
        if (xa9Var.f != xa9Var2.f || (b = xa9Var2.b()) < 0 || b >= arrayList.size() || ((m2c) arrayList.get(b)).c == null || !((m2c) arrayList.get(b)).c.pinned) {
            return false;
        }
        l2c l2cVar = u2cVar.r;
        int b2 = xa9Var.b();
        int b3 = xa9Var2.b();
        u2c u2cVar2 = l2cVar.d;
        ArrayList arrayList2 = u2cVar2.b;
        arrayList2.add(b3, (m2c) arrayList2.remove(b2));
        fa9 itemAnimator = u2cVar2.O.getItemAnimator();
        i2c i2cVar = u2cVar2.J0;
        if (itemAnimator != i2cVar) {
            u2cVar2.O.setItemAnimator(i2cVar);
        }
        l2cVar.j(b2, b3);
        return true;
    }

    @Override // ew5
    public final void q(xa9 xa9Var, int i) {
        u2c u2cVar = this.f;
        if (i != 0) {
            u2cVar.O.K0(false);
            xa9Var.a.setPressed(true);
            return;
        }
        ArrayList arrayList = u2cVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_forumTopic tL_forumTopic = ((m2c) arrayList.get(i2)).c;
            if (tL_forumTopic != null && tL_forumTopic.pinned) {
                arrayList2.add(Integer.valueOf(tL_forumTopic.id));
            }
        }
        u2cVar.getMessagesController().h4.w(arrayList2, u2cVar.a);
    }

    @Override // ew5
    public final void r(xa9 xa9Var) {
        if (xa9Var != null) {
            r2c r2cVar = (r2c) xa9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = r2cVar.O;
            u2c u2cVar = this.f;
            if (tL_forumTopic != null) {
                s1c s1cVar = u2cVar.getMessagesController().h4;
                long j = u2cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = r2cVar.O;
                s1cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            u2cVar.d1 = r2cVar;
            g2c g2cVar = u2cVar.O;
            boolean z = !r2cVar.O.hidden;
            int i = s2c.o3;
            g2cVar.D1(z, r2cVar);
            u2cVar.Z0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = r2cVar.d5;
            if (tL_forumTopic3 != null) {
                r2cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
