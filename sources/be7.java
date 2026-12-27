// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class be7 extends no9 {
    public final /* synthetic */ ie7 c;

    public be7(ie7 ie7Var) {
        this.c = ie7Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 0;
    }

    public final void E(List list) {
        ie7 ie7Var = this.c;
        ArrayList arrayList = ie7Var.c;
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
            p(!ie7Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // to9
    public final int b() {
        ie7 ie7Var = this.c;
        return ((ie7Var.c.isEmpty() || !ie7Var.x) ? 0 : 1) + ie7Var.c.size() + (!ie7Var.B ? 1 : 0);
    }

    @Override // to9
    public final int d(int i) {
        ie7 ie7Var = this.c;
        if (i != 0 || ie7Var.B) {
            return (i == b() + (-1) && !ie7Var.c.isEmpty() && ie7Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        ie7 ie7Var = this.c;
        ArrayList arrayList = ie7Var.c;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        vd7 vd7Var = (vd7) view;
        int i3 = i - (!ie7Var.B ? 1 : 0);
        LongSparseArray longSparseArray = ie7Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || ie7Var.x;
        i5b i5bVar = vd7Var.d;
        vd7Var.e = tL_chatInviteImporter;
        vd7Var.f = z;
        vd7Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        je0 je0Var = vd7Var.a;
        je0Var.q(user);
        vd7Var.b.g(user, je0Var);
        vd7Var.c.l(zfe.r(user), false);
        String s = qo6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            i5bVar.l(qo6.M0(2131748711, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            i5bVar.l(qo6.a0("RequestedToJoinAt", null, 2131745722, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            i5bVar.l(qo6.a0("AddedBy", null, 2131754354, zfe.k(user2, true), s), false);
        } else {
            i5bVar.l("", false);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        ie7 ie7Var = this.c;
        boolean z = ie7Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                ga2 ga2Var = new ga2(viewGroup.getContext(), (byte) 12);
                ga2Var.setTag(-33024);
                view = ga2Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new vd7(viewGroup.getContext(), ie7Var, z);
            } else {
                e eVar = ie7Var.g;
                aq2 aq2Var = new aq2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (ie7Var.B) {
                    qsd.h(ord.X5, eVar.getResourceProvider(), aq2Var);
                }
                aq2Var.e(ord.X5, ord.U6, -1);
                aq2Var.setViewType(15);
                aq2Var.setMemberRequestButton(z);
                aq2Var.setIsSingleCell(true);
                aq2Var.setItemsCount(1);
                aq2Var.setTag(-33024);
                view = aq2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new yn9(view);
    }
}
