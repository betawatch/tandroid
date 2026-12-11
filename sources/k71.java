// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k71 extends na {
    public final /* synthetic */ m71 d;

    public k71(m71 m71Var) {
        this.d = m71Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // df9
    public final int b() {
        return this.d.c.size();
    }

    @Override // df9
    public final int d(int i) {
        return ((l71) this.d.c.get(i)).a;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        m71 m71Var = this.d;
        ArrayList arrayList = m71Var.c;
        if (((l71) arrayList.get(i)).a == 2) {
            ajc ajcVar = (ajc) zf9Var.a;
            d71 d71Var = ((l71) arrayList.get(i)).c;
            TLObject b2 = m71Var.getMessagesController().b2(d71Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? jh6.M0(2131745557, null) : px2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            ajcVar.setSelfAsSavedMessages(true);
            ajcVar.d(b2, str, f71.f(d71Var.b), i == arrayList.size() - 1 || ((l71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View ajcVar = new ajc(4, 0, null, viewGroup.getContext(), false, false);
                hxb.h(jwb.d6, null, ajcVar);
                view2 = ajcVar;
            } else if (i == 3) {
                view = new mka(viewGroup.getContext(), (gp9) null);
            } else if (i == 4) {
                btb btbVar = new btb(viewGroup.getContext());
                btbVar.k(jh6.M0(2131747573, null), false);
                btbVar.g(-1, jwb.p7);
                hxb.h(jwb.d6, null, btbVar);
                view = btbVar;
            }
            return xz6.h(view2, view2, -1, -2);
        }
        btb btbVar2 = new btb(viewGroup.getContext());
        btbVar2.o(R.drawable.msg_contact_add, jh6.M0(2131747581, null), true);
        btbVar2.g(jwb.v6, jwb.u6);
        hxb.h(jwb.d6, null, btbVar2);
        view = btbVar2;
        view2 = view;
        return xz6.h(view2, view2, -1, -2);
    }
}
