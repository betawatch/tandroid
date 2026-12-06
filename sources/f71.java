// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f71 extends na {
    public final /* synthetic */ h71 d;

    public f71(h71 h71Var) {
        this.d = h71Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // ie9
    public final int b() {
        return this.d.c.size();
    }

    @Override // ie9
    public final int d(int i) {
        return ((g71) this.d.c.get(i)).a;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        h71 h71Var = this.d;
        ArrayList arrayList = h71Var.c;
        if (((g71) arrayList.get(i)).a == 2) {
            ric ricVar = (ric) ef9Var.a;
            y61 y61Var = ((g71) arrayList.get(i)).c;
            TLObject b2 = h71Var.getMessagesController().b2(y61Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? fg6.M0(2131745574, null) : nx2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            ricVar.setSelfAsSavedMessages(true);
            ricVar.d(b2, str, a71.f(y61Var.b), i == arrayList.size() - 1 || ((g71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View ricVar = new ric(4, 0, null, viewGroup.getContext(), false, false);
                qwb.h(svb.d6, null, ricVar);
                view2 = ricVar;
            } else if (i == 3) {
                view = new xja(viewGroup.getContext(), (to9) null);
            } else if (i == 4) {
                ksb ksbVar = new ksb(viewGroup.getContext());
                ksbVar.k(fg6.M0(2131747590, null), false);
                ksbVar.g(-1, svb.p7);
                qwb.h(svb.d6, null, ksbVar);
                view = ksbVar;
            }
            return ez6.h(view2, view2, -1, -2);
        }
        ksb ksbVar2 = new ksb(viewGroup.getContext());
        ksbVar2.o(R.drawable.msg_contact_add, fg6.M0(2131747598, null), true);
        ksbVar2.g(svb.v6, svb.u6);
        qwb.h(svb.d6, null, ksbVar2);
        view = ksbVar2;
        view2 = view;
        return ez6.h(view2, view2, -1, -2);
    }
}
