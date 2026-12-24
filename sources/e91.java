// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e91 extends oa {
    public final /* synthetic */ g91 d;

    public e91(g91 g91Var) {
        this.d = g91Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // zo9
    public final int b() {
        return this.d.c.size();
    }

    @Override // zo9
    public final int d(int i) {
        return ((f91) this.d.c.get(i)).a;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        g91 g91Var = this.d;
        ArrayList arrayList = g91Var.c;
        if (((f91) arrayList.get(i)).a == 2) {
            ewc ewcVar = (ewc) vp9Var.a;
            x81 x81Var = ((f91) arrayList.get(i)).c;
            TLObject e2 = g91Var.getMessagesController().e2(x81Var.a);
            String str = null;
            if (e2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) e2;
                str = user.self ? xo6.M0(2131745460, null) : j03.m(0, user.first_name, user.last_name);
            } else if (e2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) e2).title;
            }
            ewcVar.setSelfAsSavedMessages(true);
            ewcVar.d(e2, str, z81.f(x81Var.b), i == arrayList.size() - 1 || ((f91) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View ewcVar = new ewc(4, 0, null, viewGroup.getContext(), false, false);
                n9c.h(l8c.X5, null, ewcVar);
                view2 = ewcVar;
            } else if (i == 3) {
                view = new qva(viewGroup.getContext(), (dg9) null);
            } else if (i == 4) {
                c5c c5cVar = new c5c(viewGroup.getContext());
                c5cVar.k(xo6.M0(2131747477, null), false);
                c5cVar.g(-1, l8c.j7);
                n9c.h(l8c.X5, null, c5cVar);
                view = c5cVar;
            }
            return yz6.g(view2, view2, -1, -2);
        }
        c5c c5cVar2 = new c5c(viewGroup.getContext());
        c5cVar2.o(R.drawable.msg_contact_add, xo6.M0(2131747485, null), true);
        c5cVar2.g(l8c.p6, l8c.o6);
        n9c.h(l8c.X5, null, c5cVar2);
        view = c5cVar2;
        view2 = view;
        return yz6.g(view2, view2, -1, -2);
    }
}
