// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nd7 extends on9 {
    public final /* synthetic */ ud7 c;

    public nd7(ud7 ud7Var) {
        this.c = ud7Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 0;
    }

    public final void E(List list) {
        ud7 ud7Var = this.c;
        ArrayList arrayList = ud7Var.c;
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
            p(!ud7Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // un9
    public final int b() {
        ud7 ud7Var = this.c;
        return ((ud7Var.c.isEmpty() || !ud7Var.x) ? 0 : 1) + ud7Var.c.size() + (!ud7Var.B ? 1 : 0);
    }

    @Override // un9
    public final int d(int i) {
        ud7 ud7Var = this.c;
        if (i != 0 || ud7Var.B) {
            return (i == b() + (-1) && !ud7Var.c.isEmpty() && ud7Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        ud7 ud7Var = this.c;
        ArrayList arrayList = ud7Var.c;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        hd7 hd7Var = (hd7) view;
        int i3 = i - (!ud7Var.B ? 1 : 0);
        LongSparseArray longSparseArray = ud7Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || ud7Var.x;
        j4b j4bVar = hd7Var.d;
        hd7Var.e = tL_chatInviteImporter;
        hd7Var.f = z;
        hd7Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        je0 je0Var = hd7Var.a;
        je0Var.q(user);
        hd7Var.b.g(user, je0Var);
        hd7Var.c.l(nee.r(user), false);
        String s = oo6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            j4bVar.l(oo6.M0(2131748711, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            j4bVar.l(oo6.a0("RequestedToJoinAt", null, 2131745722, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            j4bVar.l(oo6.a0("AddedBy", null, 2131754354, nee.k(user2, true), s), false);
        } else {
            j4bVar.l("", false);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        ud7 ud7Var = this.c;
        boolean z = ud7Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                fa2 fa2Var = new fa2(viewGroup.getContext(), (byte) 12);
                fa2Var.setTag(-33024);
                view = fa2Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new hd7(viewGroup.getContext(), ud7Var, z);
            } else {
                e eVar = ud7Var.g;
                zp2 zp2Var = new zp2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (ud7Var.B) {
                    hrd.h(fqd.X5, eVar.getResourceProvider(), zp2Var);
                }
                zp2Var.e(fqd.X5, fqd.U6, -1);
                zp2Var.setViewType(15);
                zp2Var.setMemberRequestButton(z);
                zp2Var.setIsSingleCell(true);
                zp2Var.setItemsCount(1);
                zp2Var.setTag(-33024);
                view = zp2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new zm9(view);
    }
}
