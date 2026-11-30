// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c61 extends la {
    public final /* synthetic */ e61 d;

    public c61(e61 e61Var) {
        this.d = e61Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // xa9
    public final int b() {
        return this.d.c.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((d61) this.d.c.get(i)).a;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        e61 e61Var = this.d;
        ArrayList arrayList = e61Var.c;
        if (((d61) arrayList.get(i)).a == 2) {
            tec tecVar = (tec) ub9Var.a;
            v51 v51Var = ((d61) arrayList.get(i)).c;
            TLObject b2 = e61Var.getMessagesController().b2(v51Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? xd6.M0(2131745621, null) : wv2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            tecVar.setSelfAsSavedMessages(true);
            tecVar.d(b2, str, x51.f(v51Var.b), i == arrayList.size() - 1 || ((d61) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View tecVar = new tec(4, 0, null, viewGroup.getContext(), false, false);
                vsb.h(xrb.d6, null, tecVar);
                view2 = tecVar;
            } else if (i == 3) {
                view = new kga(viewGroup.getContext(), (jl9) null);
            } else if (i == 4) {
                pob pobVar = new pob(viewGroup.getContext());
                pobVar.k(xd6.M0(2131747634, null), false);
                pobVar.g(-1, xrb.p7);
                vsb.h(xrb.d6, null, pobVar);
                view = pobVar;
            }
            return uv6.h(view2, view2, -1, -2);
        }
        pob pobVar2 = new pob(viewGroup.getContext());
        pobVar2.o(R.drawable.msg_contact_add, xd6.M0(2131747642, null), true);
        pobVar2.g(xrb.v6, xrb.u6);
        vsb.h(xrb.d6, null, pobVar2);
        view = pobVar2;
        view2 = view;
        return uv6.h(view2, view2, -1, -2);
    }
}
