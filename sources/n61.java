// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n61 extends ka {
    public final /* synthetic */ p61 d;

    public n61(p61 p61Var) {
        this.d = p61Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // bc9
    public final int b() {
        return this.d.c.size();
    }

    @Override // bc9
    public final int d(int i) {
        return ((o61) this.d.c.get(i)).a;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        p61 p61Var = this.d;
        ArrayList arrayList = p61Var.c;
        if (((o61) arrayList.get(i)).a == 2) {
            yfc yfcVar = (yfc) yc9Var.a;
            g61 g61Var = ((o61) arrayList.get(i)).c;
            TLObject b2 = p61Var.getMessagesController().b2(g61Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? ve6.M0(2131745621, null) : pw2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            yfcVar.setSelfAsSavedMessages(true);
            yfcVar.d(b2, str, i61.f(g61Var.b), i == arrayList.size() - 1 || ((o61) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View yfcVar = new yfc(4, 0, null, viewGroup.getContext(), false, false);
                aub.h(ctb.d6, null, yfcVar);
                view2 = yfcVar;
            } else if (i == 3) {
                view = new oha(viewGroup.getContext(), (mm9) null);
            } else if (i == 4) {
                vpb vpbVar = new vpb(viewGroup.getContext());
                vpbVar.k(ve6.M0(2131747634, null), false);
                vpbVar.g(-1, ctb.p7);
                aub.h(ctb.d6, null, vpbVar);
                view = vpbVar;
            }
            return sw6.h(view2, view2, -1, -2);
        }
        vpb vpbVar2 = new vpb(viewGroup.getContext());
        vpbVar2.o(R.drawable.msg_contact_add, ve6.M0(2131747642, null), true);
        vpbVar2.g(ctb.v6, ctb.u6);
        aub.h(ctb.d6, null, vpbVar2);
        view = vpbVar2;
        view2 = view;
        return sw6.h(view2, view2, -1, -2);
    }
}
