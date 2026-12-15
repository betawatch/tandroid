// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n71 extends oa {
    public final /* synthetic */ p71 d;

    public n71(p71 p71Var) {
        this.d = p71Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // ig9
    public final int b() {
        return this.d.c.size();
    }

    @Override // ig9
    public final int d(int i) {
        return ((o71) this.d.c.get(i)).a;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        p71 p71Var = this.d;
        ArrayList arrayList = p71Var.c;
        if (((o71) arrayList.get(i)).a == 2) {
            alc alcVar = (alc) eh9Var.a;
            g71 g71Var = ((o71) arrayList.get(i)).c;
            TLObject b2 = p71Var.getMessagesController().b2(g71Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? hi6.M0(2131745541, null) : by2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            alcVar.setSelfAsSavedMessages(true);
            alcVar.d(b2, str, i71.f(g71Var.b), i == arrayList.size() - 1 || ((o71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View alcVar = new alc(4, 0, null, viewGroup.getContext(), false, false);
                ezb.h(cyb.X5, null, alcVar);
                view2 = alcVar;
            } else if (i == 3) {
                view = new zla(viewGroup.getContext(), (ps9) null);
            } else if (i == 4) {
                wub wubVar = new wub(viewGroup.getContext());
                wubVar.k(hi6.M0(2131747557, null), false);
                wubVar.g(-1, cyb.j7);
                ezb.h(cyb.X5, null, wubVar);
                view = wubVar;
            }
            return d37.h(view2, view2, -1, -2);
        }
        wub wubVar2 = new wub(viewGroup.getContext());
        wubVar2.o(R.drawable.msg_contact_add, hi6.M0(2131747565, null), true);
        wubVar2.g(cyb.p6, cyb.o6);
        ezb.h(cyb.X5, null, wubVar2);
        view = wubVar2;
        view2 = view;
        return d37.h(view2, view2, -1, -2);
    }
}
