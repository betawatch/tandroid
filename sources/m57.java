// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m57 extends be9 {
    public final /* synthetic */ t57 c;

    public m57(t57 t57Var) {
        this.c = t57Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 0;
    }

    public final void E(List list) {
        t57 t57Var = this.c;
        ArrayList arrayList = t57Var.c;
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
            p(!t57Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // ie9
    public final int b() {
        t57 t57Var = this.c;
        return ((t57Var.c.isEmpty() || !t57Var.x) ? 0 : 1) + t57Var.c.size() + (!t57Var.B ? 1 : 0);
    }

    @Override // ie9
    public final int d(int i) {
        t57 t57Var = this.c;
        if (i != 0 || t57Var.B) {
            return (i == b() + (-1) && !t57Var.c.isEmpty() && t57Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        t57 t57Var = this.c;
        ArrayList arrayList = t57Var.c;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        h57 h57Var = (h57) view;
        int i3 = i - (!t57Var.B ? 1 : 0);
        LongSparseArray longSparseArray = t57Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || t57Var.x;
        tta ttaVar = h57Var.d;
        h57Var.e = tL_chatInviteImporter;
        h57Var.f = z;
        h57Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        uc0 uc0Var = h57Var.a;
        uc0Var.q(user);
        h57Var.b.g(user, uc0Var);
        h57Var.c.l(ijc.r(user), false);
        String s = fg6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            ttaVar.l(fg6.M0(2131748816, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            ttaVar.l(fg6.a0("RequestedToJoinAt", null, 2131745833, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            ttaVar.l(fg6.a0("AddedBy", null, 2131754354, ijc.k(user2, true), s), false);
        } else {
            ttaVar.l("", false);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        t57 t57Var = this.c;
        boolean z = t57Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                m82 m82Var = new m82(viewGroup.getContext(), (byte) 12);
                m82Var.setTag(-33024);
                view = m82Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new h57(viewGroup.getContext(), t57Var, z);
            } else {
                e eVar = t57Var.g;
                mn2 mn2Var = new mn2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (t57Var.B) {
                    qwb.h(svb.d6, eVar.getResourceProvider(), mn2Var);
                }
                mn2Var.e(svb.d6, svb.a7, -1);
                mn2Var.setViewType(15);
                mn2Var.setMemberRequestButton(z);
                mn2Var.setIsSingleCell(true);
                mn2Var.setItemsCount(1);
                mn2Var.setTag(-33024);
                view = mn2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new md9(view);
    }
}
