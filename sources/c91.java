// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c91 extends oa {
    public final /* synthetic */ e91 d;

    public c91(e91 e91Var) {
        this.d = e91Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // zn9
    public final int b() {
        return this.d.c.size();
    }

    @Override // zn9
    public final int d(int i) {
        return ((d91) this.d.c.get(i)).a;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        e91 e91Var = this.d;
        ArrayList arrayList = e91Var.c;
        if (((d91) arrayList.get(i)).a == 2) {
            vuc vucVar = (vuc) vo9Var.a;
            v81 v81Var = ((d91) arrayList.get(i)).c;
            TLObject f2 = e91Var.getMessagesController().f2(v81Var.a);
            String str = null;
            if (f2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) f2;
                str = user.self ? uo6.M0(2131745463, null) : h03.m(0, user.first_name, user.last_name);
            } else if (f2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) f2).title;
            }
            vucVar.setSelfAsSavedMessages(true);
            vucVar.d(f2, str, x81.f(v81Var.b), i == arrayList.size() - 1 || ((d91) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View vucVar = new vuc(4, 0, null, viewGroup.getContext(), false, false);
                f8c.h(d7c.X5, null, vucVar);
                view2 = vucVar;
            } else if (i == 3) {
                view = new qua(viewGroup.getContext(), (hd9) null);
            } else if (i == 4) {
                w3c w3cVar = new w3c(viewGroup.getContext());
                w3cVar.k(uo6.M0(2131747480, null), false);
                w3cVar.g(-1, d7c.j7);
                f8c.h(d7c.X5, null, w3cVar);
                view = w3cVar;
            }
            return jz6.h(view2, view2, -1, -2);
        }
        w3c w3cVar2 = new w3c(viewGroup.getContext());
        w3cVar2.o(R.drawable.msg_contact_add, uo6.M0(2131747488, null), true);
        w3cVar2.g(d7c.p6, d7c.o6);
        f8c.h(d7c.X5, null, w3cVar2);
        view = w3cVar2;
        view2 = view;
        return jz6.h(view2, view2, -1, -2);
    }
}
