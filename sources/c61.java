// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c61 extends ka {
    public final /* synthetic */ e61 d;

    public c61(e61 e61Var) {
        this.d = e61Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // r99
    public final int b() {
        return this.d.c.size();
    }

    @Override // r99
    public final int d(int i) {
        return ((d61) this.d.c.get(i)).a;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        e61 e61Var = this.d;
        ArrayList arrayList = e61Var.c;
        if (((d61) arrayList.get(i)).a == 2) {
            mdc mdcVar = (mdc) na9Var.a;
            v51 v51Var = ((d61) arrayList.get(i)).c;
            TLObject b2 = e61Var.getMessagesController().b2(v51Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? sc6.M0(2131745621, null) : uv2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            mdcVar.setSelfAsSavedMessages(true);
            mdcVar.d(b2, str, x51.f(v51Var.b), i == arrayList.size() - 1 || ((d61) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View mdcVar = new mdc(4, 0, null, viewGroup.getContext(), false, false);
                nrb.h(pqb.d6, null, mdcVar);
                view2 = mdcVar;
            } else if (i == 3) {
                view = new efa(viewGroup.getContext(), (ck9) null);
            } else if (i == 4) {
                hnb hnbVar = new hnb(viewGroup.getContext());
                hnbVar.k(sc6.M0(2131747634, null), false);
                hnbVar.g(-1, pqb.p7);
                nrb.h(pqb.d6, null, hnbVar);
                view = hnbVar;
            }
            return uv6.h(view2, view2, -1, -2);
        }
        hnb hnbVar2 = new hnb(viewGroup.getContext());
        hnbVar2.o(R.drawable.msg_contact_add, sc6.M0(2131747642, null), true);
        hnbVar2.g(pqb.v6, pqb.u6);
        nrb.h(pqb.d6, null, hnbVar2);
        view = hnbVar2;
        view2 = view;
        return uv6.h(view2, view2, -1, -2);
    }
}
