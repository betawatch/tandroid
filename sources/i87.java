// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class i87 extends ai9 {
    public final /* synthetic */ p87 c;

    public i87(p87 p87Var) {
        this.c = p87Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 0;
    }

    public final void E(List list) {
        p87 p87Var = this.c;
        ArrayList arrayList = p87Var.c;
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
            p(!p87Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // gi9
    public final int b() {
        p87 p87Var = this.c;
        return ((p87Var.c.isEmpty() || !p87Var.x) ? 0 : 1) + p87Var.c.size() + (!p87Var.B ? 1 : 0);
    }

    @Override // gi9
    public final int d(int i) {
        p87 p87Var = this.c;
        if (i != 0 || p87Var.B) {
            return (i == b() + (-1) && !p87Var.c.isEmpty() && p87Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        p87 p87Var = this.c;
        ArrayList arrayList = p87Var.c;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        d87 d87Var = (d87) view;
        int i3 = i - (!p87Var.B ? 1 : 0);
        LongSparseArray longSparseArray = p87Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || p87Var.x;
        xxa xxaVar = d87Var.d;
        d87Var.e = tL_chatInviteImporter;
        d87Var.f = z;
        d87Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        ad0 ad0Var = d87Var.a;
        ad0Var.q(user);
        d87Var.b.g(user, ad0Var);
        d87Var.c.l(moc.r(user), false);
        String s = wi6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            xxaVar.l(wi6.M0(2131748741, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            xxaVar.l(wi6.a0("RequestedToJoinAt", null, 2131745750, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            xxaVar.l(wi6.a0("AddedBy", null, 2131754354, moc.k(user2, true), s), false);
        } else {
            xxaVar.l("", false);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        p87 p87Var = this.c;
        boolean z = p87Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                i82 i82Var = new i82(viewGroup.getContext(), (byte) 12);
                i82Var.setTag(-33024);
                view = i82Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new d87(viewGroup.getContext(), p87Var, z);
            } else {
                e eVar = p87Var.g;
                bo2 bo2Var = new bo2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (p87Var.B) {
                    r1c.h(p0c.X5, eVar.getResourceProvider(), bo2Var);
                }
                bo2Var.e(p0c.X5, p0c.U6, -1);
                bo2Var.setViewType(15);
                bo2Var.setMemberRequestButton(z);
                bo2Var.setIsSingleCell(true);
                bo2Var.setItemsCount(1);
                bo2Var.setTag(-33024);
                view = bo2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new lh9(view);
    }
}
