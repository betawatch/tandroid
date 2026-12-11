// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e67 extends xe9 {
    public final /* synthetic */ l67 c;

    public e67(l67 l67Var) {
        this.c = l67Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 0;
    }

    public final void E(List list) {
        l67 l67Var = this.c;
        ArrayList arrayList = l67Var.c;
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
            p(!l67Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // df9
    public final int b() {
        l67 l67Var = this.c;
        return ((l67Var.c.isEmpty() || !l67Var.x) ? 0 : 1) + l67Var.c.size() + (!l67Var.B ? 1 : 0);
    }

    @Override // df9
    public final int d(int i) {
        l67 l67Var = this.c;
        if (i != 0 || l67Var.B) {
            return (i == b() + (-1) && !l67Var.c.isEmpty() && l67Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        l67 l67Var = this.c;
        ArrayList arrayList = l67Var.c;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        z57 z57Var = (z57) view;
        int i3 = i - (!l67Var.B ? 1 : 0);
        LongSparseArray longSparseArray = l67Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || l67Var.x;
        kua kuaVar = z57Var.d;
        z57Var.e = tL_chatInviteImporter;
        z57Var.f = z;
        z57Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        zc0 zc0Var = z57Var.a;
        zc0Var.q(user);
        z57Var.b.g(user, zc0Var);
        z57Var.c.l(rjc.r(user), false);
        String s = jh6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            kuaVar.l(jh6.M0(2131748799, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            kuaVar.l(jh6.a0("RequestedToJoinAt", null, 2131745816, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            kuaVar.l(jh6.a0("AddedBy", null, 2131754354, rjc.k(user2, true), s), false);
        } else {
            kuaVar.l("", false);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        l67 l67Var = this.c;
        boolean z = l67Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                n82 n82Var = new n82(viewGroup.getContext(), (byte) 12);
                n82Var.setTag(-33024);
                view = n82Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new z57(viewGroup.getContext(), l67Var, z);
            } else {
                e eVar = l67Var.g;
                rn2 rn2Var = new rn2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (l67Var.B) {
                    hxb.h(jwb.d6, eVar.getResourceProvider(), rn2Var);
                }
                rn2Var.e(jwb.d6, jwb.a7, -1);
                rn2Var.setViewType(15);
                rn2Var.setMemberRequestButton(z);
                rn2Var.setIsSingleCell(true);
                rn2Var.setItemsCount(1);
                rn2Var.setTag(-33024);
                view = rn2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new ie9(view);
    }
}
