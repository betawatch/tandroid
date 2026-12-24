// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class je7 extends to9 {
    public final /* synthetic */ qe7 c;

    public je7(qe7 qe7Var) {
        this.c = qe7Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 0;
    }

    public final void E(List list) {
        qe7 qe7Var = this.c;
        ArrayList arrayList = qe7Var.c;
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
            p(!qe7Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // zo9
    public final int b() {
        qe7 qe7Var = this.c;
        return ((qe7Var.c.isEmpty() || !qe7Var.x) ? 0 : 1) + qe7Var.c.size() + (!qe7Var.B ? 1 : 0);
    }

    @Override // zo9
    public final int d(int i) {
        qe7 qe7Var = this.c;
        if (i != 0 || qe7Var.B) {
            return (i == b() + (-1) && !qe7Var.c.isEmpty() && qe7Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        qe7 qe7Var = this.c;
        ArrayList arrayList = qe7Var.c;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        de7 de7Var = (de7) view;
        int i3 = i - (!qe7Var.B ? 1 : 0);
        LongSparseArray longSparseArray = qe7Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || qe7Var.x;
        p5b p5bVar = de7Var.d;
        de7Var.e = tL_chatInviteImporter;
        de7Var.f = z;
        de7Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        le0 le0Var = de7Var.a;
        le0Var.q(user);
        de7Var.b.g(user, le0Var);
        de7Var.c.l(uwc.r(user), false);
        String s = xo6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            p5bVar.l(xo6.M0(2131748708, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            p5bVar.l(xo6.a0("RequestedToJoinAt", null, 2131745719, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            p5bVar.l(xo6.a0("AddedBy", null, 2131754354, uwc.k(user2, true), s), false);
        } else {
            p5bVar.l("", false);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        qe7 qe7Var = this.c;
        boolean z = qe7Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                na2 na2Var = new na2(viewGroup.getContext(), (byte) 12);
                na2Var.setTag(-33024);
                view = na2Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new de7(viewGroup.getContext(), qe7Var, z);
            } else {
                e eVar = qe7Var.g;
                iq2 iq2Var = new iq2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (qe7Var.B) {
                    n9c.h(l8c.X5, eVar.getResourceProvider(), iq2Var);
                }
                iq2Var.e(l8c.X5, l8c.U6, -1);
                iq2Var.setViewType(15);
                iq2Var.setMemberRequestButton(z);
                iq2Var.setIsSingleCell(true);
                iq2Var.setItemsCount(1);
                iq2Var.setTag(-33024);
                view = iq2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new eo9(view);
    }
}
