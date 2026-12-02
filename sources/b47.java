// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class b47 extends tb9 {
    public final /* synthetic */ i47 c;

    public b47(i47 i47Var) {
        this.c = i47Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 0;
    }

    public final void E(List list) {
        i47 i47Var = this.c;
        ArrayList arrayList = i47Var.c;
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
            p(!i47Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // cc9
    public final int b() {
        i47 i47Var = this.c;
        return ((i47Var.c.isEmpty() || !i47Var.x) ? 0 : 1) + i47Var.c.size() + (!i47Var.B ? 1 : 0);
    }

    @Override // cc9
    public final int d(int i) {
        i47 i47Var = this.c;
        if (i != 0 || i47Var.B) {
            return (i == b() + (-1) && !i47Var.c.isEmpty() && i47Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        i47 i47Var = this.c;
        ArrayList arrayList = i47Var.c;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        w37 w37Var = (w37) view;
        int i3 = i - (!i47Var.B ? 1 : 0);
        LongSparseArray longSparseArray = i47Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || i47Var.x;
        era eraVar = w37Var.d;
        w37Var.e = tL_chatInviteImporter;
        w37Var.f = z;
        w37Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        bc0 bc0Var = w37Var.a;
        bc0Var.q(user);
        w37Var.b.g(user, bc0Var);
        w37Var.c.l(rgc.r(user), false);
        String s = ue6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            eraVar.l(ue6.M0(2131748815, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            eraVar.l(ue6.a0("RequestedToJoinAt", null, 2131745874, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            eraVar.l(ue6.a0("AddedBy", null, 2131754354, rgc.k(user2, true), s), false);
        } else {
            eraVar.l("", false);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        i47 i47Var = this.c;
        boolean z = i47Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                u72 u72Var = new u72(viewGroup.getContext(), (byte) 12);
                u72Var.setTag(-33024);
                view = u72Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new w37(viewGroup.getContext(), i47Var, z);
            } else {
                e eVar = i47Var.g;
                um2 um2Var = new um2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (i47Var.B) {
                    cub.h(etb.d6, eVar.getResourceProvider(), um2Var);
                }
                um2Var.e(etb.d6, etb.a7, -1);
                um2Var.setViewType(15);
                um2Var.setMemberRequestButton(z);
                um2Var.setIsSingleCell(true);
                um2Var.setItemsCount(1);
                um2Var.setTag(-33024);
                view = um2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new eb9(view);
    }
}
