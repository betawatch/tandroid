// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b71 extends la {
    public final /* synthetic */ d71 d;

    public b71(d71 d71Var) {
        this.d = d71Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // aa9
    public final int b() {
        return this.d.c.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((c71) this.d.c.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        d71 d71Var = this.d;
        ArrayList arrayList = d71Var.c;
        if (((c71) arrayList.get(i)).a == 2) {
            xdc xdcVar = (xdc) xa9Var.a;
            u61 u61Var = ((c71) arrayList.get(i)).c;
            TLObject c2 = d71Var.getMessagesController().c2(u61Var.a);
            String str = null;
            if (c2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) c2;
                str = user.self ? nd6.M0(2131745597, null) : rw2.m(0, user.first_name, user.last_name);
            } else if (c2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) c2).title;
            }
            xdcVar.setSelfAsSavedMessages(true);
            xdcVar.d(c2, str, w61.f(u61Var.b), i == arrayList.size() - 1 || ((c71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View xdcVar = new xdc(4, 0, null, viewGroup.getContext(), false, false);
                asb.h(brb.d6, null, xdcVar);
                view2 = xdcVar;
            } else if (i == 3) {
                view = new kfa(viewGroup.getContext(), (mk9) null);
            } else if (i == 4) {
                tnb tnbVar = new tnb(viewGroup.getContext());
                tnbVar.k(nd6.M0(2131747610, null), false);
                tnbVar.g(-1, brb.p7);
                asb.h(brb.d6, null, tnbVar);
                view = tnbVar;
            }
            return ow6.h(view2, view2, -1, -2);
        }
        tnb tnbVar2 = new tnb(viewGroup.getContext());
        tnbVar2.o(R.drawable.msg_contact_add, nd6.M0(2131747618, null), true);
        tnbVar2.g(brb.v6, brb.u6);
        asb.h(brb.d6, null, tnbVar2);
        view = tnbVar2;
        view2 = view;
        return ow6.h(view2, view2, -1, -2);
    }
}
