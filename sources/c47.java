// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c47 extends sb9 {
    public final /* synthetic */ j47 c;

    public c47(j47 j47Var) {
        this.c = j47Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 0;
    }

    public final void E(List list) {
        j47 j47Var = this.c;
        ArrayList arrayList = j47Var.c;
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
            p(!j47Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // bc9
    public final int b() {
        j47 j47Var = this.c;
        return ((j47Var.c.isEmpty() || !j47Var.x) ? 0 : 1) + j47Var.c.size() + (!j47Var.B ? 1 : 0);
    }

    @Override // bc9
    public final int d(int i) {
        j47 j47Var = this.c;
        if (i != 0 || j47Var.B) {
            return (i == b() + (-1) && !j47Var.c.isEmpty() && j47Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        j47 j47Var = this.c;
        ArrayList arrayList = j47Var.c;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        x37 x37Var = (x37) view;
        int i3 = i - (!j47Var.B ? 1 : 0);
        LongSparseArray longSparseArray = j47Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || j47Var.x;
        dra draVar = x37Var.d;
        x37Var.e = tL_chatInviteImporter;
        x37Var.f = z;
        x37Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        bc0 bc0Var = x37Var.a;
        bc0Var.q(user);
        x37Var.b.g(user, bc0Var);
        x37Var.c.l(ogc.r(user), false);
        String s = ve6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            draVar.l(ve6.M0(2131748815, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            draVar.l(ve6.a0("RequestedToJoinAt", null, 2131745879, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            draVar.l(ve6.a0("AddedBy", null, 2131754354, ogc.k(user2, true), s), false);
        } else {
            draVar.l("", false);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        j47 j47Var = this.c;
        boolean z = j47Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                u72 u72Var = new u72(viewGroup.getContext(), (byte) 12);
                u72Var.setTag(-33024);
                view = u72Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new x37(viewGroup.getContext(), j47Var, z);
            } else {
                e eVar = j47Var.g;
                um2 um2Var = new um2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (j47Var.B) {
                    aub.h(ctb.d6, eVar.getResourceProvider(), um2Var);
                }
                um2Var.e(ctb.d6, ctb.a7, -1);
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
        return new db9(view);
    }
}
