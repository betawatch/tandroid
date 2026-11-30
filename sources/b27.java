// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b27 extends k99 {
    public final /* synthetic */ i27 c;

    public b27(i27 i27Var) {
        this.c = i27Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 0;
    }

    public final void E(List list) {
        i27 i27Var = this.c;
        ArrayList arrayList = i27Var.c;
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
            p(!i27Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // r99
    public final int b() {
        i27 i27Var = this.c;
        return ((i27Var.c.isEmpty() || !i27Var.x) ? 0 : 1) + i27Var.c.size() + (!i27Var.B ? 1 : 0);
    }

    @Override // r99
    public final int d(int i) {
        i27 i27Var = this.c;
        if (i != 0 || i27Var.B) {
            return (i == b() + (-1) && !i27Var.c.isEmpty() && i27Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        i27 i27Var = this.c;
        ArrayList arrayList = i27Var.c;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        w17 w17Var = (w17) view;
        int i3 = i - (!i27Var.B ? 1 : 0);
        LongSparseArray longSparseArray = i27Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || i27Var.x;
        qoa qoaVar = w17Var.d;
        w17Var.e = tL_chatInviteImporter;
        w17Var.f = z;
        w17Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        rb0 rb0Var = w17Var.a;
        rb0Var.q(user);
        w17Var.b.g(user, rb0Var);
        w17Var.c.l(cec.r(user), false);
        String s = sc6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            qoaVar.l(sc6.M0(2131748815, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            qoaVar.l(sc6.a0("RequestedToJoinAt", null, 2131745879, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            qoaVar.l(sc6.a0("AddedBy", null, 2131754354, cec.k(user2, true), s), false);
        } else {
            qoaVar.l("", false);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        i27 i27Var = this.c;
        boolean z = i27Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                z62 z62Var = new z62(viewGroup.getContext(), (byte) 12);
                z62Var.setTag(-33024);
                view = z62Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new w17(viewGroup.getContext(), i27Var, z);
            } else {
                e eVar = i27Var.g;
                am2 am2Var = new am2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (i27Var.B) {
                    nrb.h(pqb.d6, eVar.getResourceProvider(), am2Var);
                }
                am2Var.e(pqb.d6, pqb.a7, -1);
                am2Var.setViewType(15);
                am2Var.setMemberRequestButton(z);
                am2Var.setIsSingleCell(true);
                am2Var.setItemsCount(1);
                am2Var.setTag(-33024);
                view = am2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new v89(view);
    }
}
