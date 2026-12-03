// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class a71 extends la {
    public final /* synthetic */ c71 d;

    public a71(c71 c71Var) {
        this.d = c71Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // sc9
    public final int b() {
        return this.d.c.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((b71) this.d.c.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        c71 c71Var = this.d;
        ArrayList arrayList = c71Var.c;
        if (((b71) arrayList.get(i)).a == 2) {
            vgc vgcVar = (vgc) pd9Var.a;
            t61 t61Var = ((b71) arrayList.get(i)).c;
            TLObject b2 = c71Var.getMessagesController().b2(t61Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? qf6.M0(2131745613, null) : jx2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            vgcVar.setSelfAsSavedMessages(true);
            vgcVar.d(b2, str, v61.f(t61Var.b), i == arrayList.size() - 1 || ((b71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View vgcVar = new vgc(4, 0, null, viewGroup.getContext(), false, false);
                uub.h(wtb.d6, null, vgcVar);
                view2 = vgcVar;
            } else if (i == 3) {
                view = new fia(viewGroup.getContext(), (ep9) null);
            } else if (i == 4) {
                qqb qqbVar = new qqb(viewGroup.getContext());
                qqbVar.k(qf6.M0(2131747629, null), false);
                qqbVar.g(-1, wtb.p7);
                uub.h(wtb.d6, null, qqbVar);
                view = qqbVar;
            }
            return x07.h(view2, view2, -1, -2);
        }
        qqb qqbVar2 = new qqb(viewGroup.getContext());
        qqbVar2.o(R.drawable.msg_contact_add, qf6.M0(2131747637, null), true);
        qqbVar2.g(wtb.v6, wtb.u6);
        uub.h(wtb.d6, null, qqbVar2);
        view = qqbVar2;
        view2 = view;
        return x07.h(view2, view2, -1, -2);
    }
}
