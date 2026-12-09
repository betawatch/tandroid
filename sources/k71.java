// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k71 extends oa {
    public final /* synthetic */ m71 d;

    public k71(m71 m71Var) {
        this.d = m71Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // mf9
    public final int b() {
        return this.d.c.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((l71) this.d.c.get(i)).a;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        m71 m71Var = this.d;
        ArrayList arrayList = m71Var.c;
        if (((l71) arrayList.get(i)).a == 2) {
            kjc kjcVar = (kjc) ig9Var.a;
            d71 d71Var = ((l71) arrayList.get(i)).c;
            TLObject b2 = m71Var.getMessagesController().b2(d71Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? kh6.M0(2131745565, null) : sx2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            kjcVar.setSelfAsSavedMessages(true);
            kjcVar.d(b2, str, f71.f(d71Var.b), i == arrayList.size() - 1 || ((l71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View kjcVar = new kjc(4, 0, null, viewGroup.getContext(), false, false);
                lxb.h(nwb.d6, null, kjcVar);
                view2 = kjcVar;
            } else if (i == 3) {
                view = new ska(viewGroup.getContext(), (op9) null);
            } else if (i == 4) {
                gtb gtbVar = new gtb(viewGroup.getContext());
                gtbVar.k(kh6.M0(2131747581, null), false);
                gtbVar.g(-1, nwb.p7);
                lxb.h(nwb.d6, null, gtbVar);
                view = gtbVar;
            }
            return j07.h(view2, view2, -1, -2);
        }
        gtb gtbVar2 = new gtb(viewGroup.getContext());
        gtbVar2.o(R.drawable.msg_contact_add, kh6.M0(2131747589, null), true);
        gtbVar2.g(nwb.v6, nwb.u6);
        lxb.h(nwb.d6, null, gtbVar2);
        view = gtbVar2;
        view2 = view;
        return j07.h(view2, view2, -1, -2);
    }
}
