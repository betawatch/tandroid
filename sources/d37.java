// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d37 extends qa9 {
    public final /* synthetic */ k37 c;

    public d37(k37 k37Var) {
        this.c = k37Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 0;
    }

    public final void E(List list) {
        k37 k37Var = this.c;
        ArrayList arrayList = k37Var.c;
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
            p(!k37Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // xa9
    public final int b() {
        k37 k37Var = this.c;
        return ((k37Var.c.isEmpty() || !k37Var.x) ? 0 : 1) + k37Var.c.size() + (!k37Var.B ? 1 : 0);
    }

    @Override // xa9
    public final int d(int i) {
        k37 k37Var = this.c;
        if (i != 0 || k37Var.B) {
            return (i == b() + (-1) && !k37Var.c.isEmpty() && k37Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        k37 k37Var = this.c;
        ArrayList arrayList = k37Var.c;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        y27 y27Var = (y27) view;
        int i3 = i - (!k37Var.B ? 1 : 0);
        LongSparseArray longSparseArray = k37Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || k37Var.x;
        xpa xpaVar = y27Var.d;
        y27Var.e = tL_chatInviteImporter;
        y27Var.f = z;
        y27Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        rb0 rb0Var = y27Var.a;
        rb0Var.q(user);
        y27Var.b.g(user, rb0Var);
        y27Var.c.l(jfc.r(user), false);
        String s = xd6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            xpaVar.l(xd6.M0(2131748815, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            xpaVar.l(xd6.a0("RequestedToJoinAt", null, 2131745879, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            xpaVar.l(xd6.a0("AddedBy", null, 2131754354, jfc.k(user2, true), s), false);
        } else {
            xpaVar.l("", false);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        k37 k37Var = this.c;
        boolean z = k37Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                a72 a72Var = new a72(viewGroup.getContext(), (byte) 12);
                a72Var.setTag(-33024);
                view = a72Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new y27(viewGroup.getContext(), k37Var, z);
            } else {
                e eVar = k37Var.g;
                bm2 bm2Var = new bm2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (k37Var.B) {
                    vsb.h(xrb.d6, eVar.getResourceProvider(), bm2Var);
                }
                bm2Var.e(xrb.d6, xrb.a7, -1);
                bm2Var.setViewType(15);
                bm2Var.setMemberRequestButton(z);
                bm2Var.setIsSingleCell(true);
                bm2Var.setItemsCount(1);
                bm2Var.setTag(-33024);
                view = bm2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new ba9(view);
    }
}
