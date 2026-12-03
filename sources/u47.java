// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u47 extends kc9 {
    public final /* synthetic */ b57 c;

    public u47(b57 b57Var) {
        this.c = b57Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 0;
    }

    public final void E(List list) {
        b57 b57Var = this.c;
        ArrayList arrayList = b57Var.c;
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
            p(!b57Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // rc9
    public final int b() {
        b57 b57Var = this.c;
        return ((b57Var.c.isEmpty() || !b57Var.x) ? 0 : 1) + b57Var.c.size() + (!b57Var.B ? 1 : 0);
    }

    @Override // rc9
    public final int d(int i) {
        b57 b57Var = this.c;
        if (i != 0 || b57Var.B) {
            return (i == b() + (-1) && !b57Var.c.isEmpty() && b57Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        b57 b57Var = this.c;
        ArrayList arrayList = b57Var.c;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        p47 p47Var = (p47) view;
        int i3 = i - (!b57Var.B ? 1 : 0);
        LongSparseArray longSparseArray = b57Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || b57Var.x;
        tra traVar = p47Var.d;
        p47Var.e = tL_chatInviteImporter;
        p47Var.f = z;
        p47Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        oc0 oc0Var = p47Var.a;
        oc0Var.q(user);
        p47Var.b.g(user, oc0Var);
        p47Var.c.l(lhc.r(user), false);
        String s = of6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            traVar.l(of6.M0(2131748815, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            traVar.l(of6.a0("RequestedToJoinAt", null, 2131745874, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            traVar.l(of6.a0("AddedBy", null, 2131754354, lhc.k(user2, true), s), false);
        } else {
            traVar.l("", false);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        b57 b57Var = this.c;
        boolean z = b57Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                h82 h82Var = new h82(viewGroup.getContext(), (byte) 12);
                h82Var.setTag(-33024);
                view = h82Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new p47(viewGroup.getContext(), b57Var, z);
            } else {
                e eVar = b57Var.g;
                in2 in2Var = new in2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (b57Var.B) {
                    uub.h(wtb.d6, eVar.getResourceProvider(), in2Var);
                }
                in2Var.e(wtb.d6, wtb.a7, -1);
                in2Var.setViewType(15);
                in2Var.setMemberRequestButton(z);
                in2Var.setIsSingleCell(true);
                in2Var.setItemsCount(1);
                in2Var.setTag(-33024);
                view = in2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new vb9(view);
    }
}
