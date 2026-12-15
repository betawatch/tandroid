// default package

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d77 extends dg9 {
    public final /* synthetic */ k77 c;

    public d77(k77 k77Var) {
        this.c = k77Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 0;
    }

    public final void E(List list) {
        k77 k77Var = this.c;
        ArrayList arrayList = k77Var.c;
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
            p(!k77Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // jg9
    public final int b() {
        k77 k77Var = this.c;
        return ((k77Var.c.isEmpty() || !k77Var.x) ? 0 : 1) + k77Var.c.size() + (!k77Var.B ? 1 : 0);
    }

    @Override // jg9
    public final int d(int i) {
        k77 k77Var = this.c;
        if (i != 0 || k77Var.B) {
            return (i == b() + (-1) && !k77Var.c.isEmpty() && k77Var.x) ? 4 : 0;
        }
        return 2;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        k77 k77Var = this.c;
        ArrayList arrayList = k77Var.c;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        y67 y67Var = (y67) view;
        int i3 = i - (!k77Var.B ? 1 : 0);
        LongSparseArray longSparseArray = k77Var.d;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
        boolean z = i3 != arrayList.size() - 1 || k77Var.x;
        wva wvaVar = y67Var.d;
        y67Var.e = tL_chatInviteImporter;
        y67Var.f = z;
        y67Var.setWillNotDraw(!z);
        TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
        ad0 ad0Var = y67Var.a;
        ad0Var.q(user);
        y67Var.b.g(user, ad0Var);
        y67Var.c.l(tlc.r(user), false);
        String s = ii6.s(tL_chatInviteImporter.date, false);
        if (tL_chatInviteImporter.via_chatlist) {
            wvaVar.l(ii6.M0(2131748790, null), false);
            return;
        }
        long j = tL_chatInviteImporter.approved_by;
        if (j == 0) {
            wvaVar.l(ii6.a0("RequestedToJoinAt", null, 2131745800, s), false);
            return;
        }
        TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
        if (user2 != null) {
            wvaVar.l(ii6.a0("AddedBy", null, 2131754354, tlc.k(user2, true), s), false);
        } else {
            wvaVar.l("", false);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        k77 k77Var = this.c;
        boolean z = k77Var.a;
        if (i != 1) {
            byte b = 2;
            if (i == 2) {
                n82 n82Var = new n82(viewGroup.getContext(), (byte) 12);
                n82Var.setTag(-33024);
                view = n82Var;
            } else if (i == 3) {
                view = new View(viewGroup.getContext());
            } else if (i != 4) {
                view = new y67(viewGroup.getContext(), k77Var, z);
            } else {
                e eVar = k77Var.g;
                do2 do2Var = new do2(eVar.getParentActivity(), eVar.getResourceProvider(), b);
                if (k77Var.B) {
                    gzb.h(eyb.X5, eVar.getResourceProvider(), do2Var);
                }
                do2Var.e(eyb.X5, eyb.U6, -1);
                do2Var.setViewType(15);
                do2Var.setMemberRequestButton(z);
                do2Var.setIsSingleCell(true);
                do2Var.setItemsCount(1);
                do2Var.setTag(-33024);
                view = do2Var;
            }
        } else {
            view = new View(viewGroup.getContext());
        }
        return new of9(view);
    }
}
