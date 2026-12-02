// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class n61 extends ka {
    public final /* synthetic */ p61 d;

    public n61(p61 p61Var) {
        this.d = p61Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // cc9
    public final int b() {
        return this.d.c.size();
    }

    @Override // cc9
    public final int d(int i) {
        return ((o61) this.d.c.get(i)).a;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        p61 p61Var = this.d;
        ArrayList arrayList = p61Var.c;
        if (((o61) arrayList.get(i)).a == 2) {
            agc agcVar = (agc) zc9Var.a;
            g61 g61Var = ((o61) arrayList.get(i)).c;
            TLObject b2 = p61Var.getMessagesController().b2(g61Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? ue6.M0(2131745616, null) : pw2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            agcVar.setSelfAsSavedMessages(true);
            agcVar.d(b2, str, i61.f(g61Var.b), i == arrayList.size() - 1 || ((o61) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View agcVar = new agc(4, 0, null, viewGroup.getContext(), false, false);
                cub.h(etb.d6, null, agcVar);
                view2 = agcVar;
            } else if (i == 3) {
                view = new pha(viewGroup.getContext(), (nm9) null);
            } else if (i == 4) {
                xpb xpbVar = new xpb(viewGroup.getContext());
                xpbVar.k(ue6.M0(2131747629, null), false);
                xpbVar.g(-1, etb.p7);
                cub.h(etb.d6, null, xpbVar);
                view = xpbVar;
            }
            return rw6.h(view2, view2, -1, -2);
        }
        xpb xpbVar2 = new xpb(viewGroup.getContext());
        xpbVar2.o(R.drawable.msg_contact_add, ue6.M0(2131747637, null), true);
        xpbVar2.g(etb.v6, etb.u6);
        cub.h(etb.d6, null, xpbVar2);
        view = xpbVar2;
        view2 = view;
        return rw6.h(view2, view2, -1, -2);
    }
}
