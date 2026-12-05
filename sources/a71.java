// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a71 extends la {
    public final /* synthetic */ c71 d;

    public a71(c71 c71Var) {
        this.d = c71Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // yd9
    public final int b() {
        return this.d.c.size();
    }

    @Override // yd9
    public final int d(int i) {
        return ((b71) this.d.c.get(i)).a;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        c71 c71Var = this.d;
        ArrayList arrayList = c71Var.c;
        if (((b71) arrayList.get(i)).a == 2) {
            kic kicVar = (kic) ue9Var.a;
            t61 t61Var = ((b71) arrayList.get(i)).c;
            TLObject b2 = c71Var.getMessagesController().b2(t61Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? ag6.M0(2131745573, null) : ix2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            kicVar.setSelfAsSavedMessages(true);
            kicVar.d(b2, str, v61.f(t61Var.b), i == arrayList.size() - 1 || ((b71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View kicVar = new kic(4, 0, null, viewGroup.getContext(), false, false);
                jwb.h(lvb.d6, null, kicVar);
                view2 = kicVar;
            } else if (i == 3) {
                view = new mja(viewGroup.getContext(), (io9) null);
            } else if (i == 4) {
                dsb dsbVar = new dsb(viewGroup.getContext());
                dsbVar.k(ag6.M0(2131747589, null), false);
                dsbVar.g(-1, lvb.p7);
                jwb.h(lvb.d6, null, dsbVar);
                view = dsbVar;
            }
            return wx6.h(view2, view2, -1, -2);
        }
        dsb dsbVar2 = new dsb(viewGroup.getContext());
        dsbVar2.o(R.drawable.msg_contact_add, ag6.M0(2131747597, null), true);
        dsbVar2.g(lvb.v6, lvb.u6);
        jwb.h(lvb.d6, null, dsbVar2);
        view = dsbVar2;
        view2 = view;
        return wx6.h(view2, view2, -1, -2);
    }
}
