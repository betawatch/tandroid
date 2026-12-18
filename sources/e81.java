// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e81 extends oa {
    public final /* synthetic */ g81 d;

    public e81(g81 g81Var) {
        this.d = g81Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // gn9
    public final int b() {
        return this.d.c.size();
    }

    @Override // gn9
    public final int d(int i) {
        return ((f81) this.d.c.get(i)).a;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        g81 g81Var = this.d;
        ArrayList arrayList = g81Var.c;
        if (((f81) arrayList.get(i)).a == 2) {
            wtc wtcVar = (wtc) co9Var.a;
            x71 x71Var = ((f81) arrayList.get(i)).c;
            TLObject b2 = g81Var.getMessagesController().b2(x71Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? on6.M0(2131745505, null) : gz2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            wtcVar.setSelfAsSavedMessages(true);
            wtcVar.d(b2, str, z71.f(x71Var.b), i == arrayList.size() - 1 || ((f81) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View wtcVar = new wtc(4, 0, null, viewGroup.getContext(), false, false);
                m7c.h(j6c.X5, null, wtcVar);
                view2 = wtcVar;
            } else if (i == 3) {
                view = new aua(viewGroup.getContext(), (le9) null);
            } else if (i == 4) {
                b3c b3cVar = new b3c(viewGroup.getContext());
                b3cVar.k(on6.M0(2131747521, null), false);
                b3cVar.g(-1, j6c.j7);
                m7c.h(j6c.X5, null, b3cVar);
                view = b3cVar;
            }
            return ny6.g(view2, view2, -1, -2);
        }
        b3c b3cVar2 = new b3c(viewGroup.getContext());
        b3cVar2.o(R.drawable.msg_contact_add, on6.M0(2131747529, null), true);
        b3cVar2.g(j6c.p6, j6c.o6);
        m7c.h(j6c.X5, null, b3cVar2);
        view = b3cVar2;
        view2 = view;
        return ny6.g(view2, view2, -1, -2);
    }
}
