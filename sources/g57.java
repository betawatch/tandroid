// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g57 extends sd9 {
    public final /* synthetic */ n57 c;

    public g57(n57 n57Var) {
        this.c = n57Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 0;
    }

    public final void E(List list) {
        n57 n57Var = this.c;
        ArrayList arrayList = n57Var.c;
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
            p(!n57Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // yd9
    public final int b() {
        n57 n57Var = this.c;
        return ((n57Var.c.isEmpty() || !n57Var.x) ? 0 : 1) + n57Var.c.size() + (!n57Var.B ? 1 : 0);
    }

    @Override // yd9
    public final int d(int i) {
        n57 n57Var = this.c;
        if (i != 0 || n57Var.B) {
            return (i == b() + (-1) && !n57Var.c.isEmpty() && n57Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        n57 n57Var = this.c;
        ArrayList arrayList = n57Var.c;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        b57 b57Var = (b57) view;
        int i3 = i - (!n57Var.B ? 1 : 0);
        LongSparseArray longSparseArray = n57Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || n57Var.x;
        gta gtaVar = b57Var.d;
        b57Var.e = tL_chatInviteImporter;
        b57Var.f = z;
        b57Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        pc0 pc0Var = b57Var.a;
        pc0Var.q(user);
        b57Var.b.g(user, pc0Var);
        b57Var.c.l(bjc.r(user), false);
        String s = ag6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            gtaVar.l(ag6.M0(2131748815, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            gtaVar.l(ag6.a0("RequestedToJoinAt", null, 2131745832, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            gtaVar.l(ag6.a0("AddedBy", null, 2131754354, bjc.k(user2, true), s), false);
        } else {
            gtaVar.l("", false);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        n57 n57Var = this.c;
        boolean z = n57Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                h82 h82Var = new h82(viewGroup.getContext(), (byte) 12);
                h82Var.setTag(-33024);
                view = h82Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new b57(viewGroup.getContext(), n57Var, z);
            } else {
                e eVar = n57Var.g;
                in2 in2Var = new in2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (n57Var.B) {
                    jwb.h(lvb.d6, eVar.getResourceProvider(), in2Var);
                }
                in2Var.e(lvb.d6, lvb.a7, -1);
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
        return new dd9(view);
    }
}
