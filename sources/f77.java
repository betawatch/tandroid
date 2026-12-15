// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f77 extends fg9 {
    public final /* synthetic */ m77 c;

    public f77(m77 m77Var) {
        this.c = m77Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 0;
    }

    public final void E(List list) {
        m77 m77Var = this.c;
        ArrayList arrayList = m77Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((TLRPC.TL_chatInviteImporter) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((TLRPC.TL_chatInviteImporter) list.get(i2)).user_id == j) {
                    list.remove(i);
                    i--;
                    break;
                }
                i2++;
            }
            i++;
        }
        arrayList.clear();
        arrayList.addAll(list);
        if (isEmpty) {
            p(!m77Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // lg9
    public final int b() {
        m77 m77Var = this.c;
        return ((m77Var.c.isEmpty() || !m77Var.x) ? 0 : 1) + m77Var.c.size() + (!m77Var.B ? 1 : 0);
    }

    @Override // lg9
    public final int d(int i) {
        m77 m77Var = this.c;
        if (i != 0 || m77Var.B) {
            return (i == b() + (-1) && !m77Var.c.isEmpty() && m77Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        m77 m77Var = this.c;
        ArrayList arrayList = m77Var.c;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        a77 a77Var = (a77) view;
        int i3 = i - (!m77Var.B ? 1 : 0);
        LongSparseArray longSparseArray = m77Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || m77Var.x;
        yva yvaVar = a77Var.d;
        a77Var.e = tL_chatInviteImporter;
        a77Var.f = z;
        a77Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        ad0 ad0Var = a77Var.a;
        ad0Var.q(user);
        a77Var.b.g(user, ad0Var);
        a77Var.c.l(wlc.r(user), false);
        String s = ki6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            yvaVar.l(ki6.M0(2131748790, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            yvaVar.l(ki6.a0("RequestedToJoinAt", null, 2131745800, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            yvaVar.l(ki6.a0("AddedBy", null, 2131754354, wlc.k(user2, true), s), false);
        } else {
            yvaVar.l("", false);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        m77 m77Var = this.c;
        boolean z = m77Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                n82 n82Var = new n82(viewGroup.getContext(), (byte) 12);
                n82Var.setTag(-33024);
                view = n82Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new a77(viewGroup.getContext(), m77Var, z);
            } else {
                e eVar = m77Var.g;
                do2 do2Var = new do2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (m77Var.B) {
                    izb.h(gyb.X5, eVar.getResourceProvider(), do2Var);
                }
                do2Var.e(gyb.X5, gyb.U6, -1);
                do2Var.setViewType(15);
                do2Var.setMemberRequestButton(z);
                do2Var.setIsSingleCell(true);
                do2Var.setItemsCount(1);
                do2Var.setTag(-33024);
                view = do2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new qf9(view);
    }
}
