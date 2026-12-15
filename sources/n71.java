// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n71 extends oa {
    public final /* synthetic */ p71 d;

    public n71(p71 p71Var) {
        this.d = p71Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // lg9
    public final int b() {
        return this.d.c.size();
    }

    @Override // lg9
    public final int d(int i) {
        return ((o71) this.d.c.get(i)).a;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        p71 p71Var = this.d;
        ArrayList arrayList = p71Var.c;
        if (((o71) arrayList.get(i)).a == 2) {
            elc elcVar = (elc) hh9Var.a;
            g71 g71Var = ((o71) arrayList.get(i)).c;
            TLObject b2 = p71Var.getMessagesController().b2(g71Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? ki6.M0(2131745541, null) : by2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            elcVar.setSelfAsSavedMessages(true);
            elcVar.d(b2, str, i71.f(g71Var.b), i == arrayList.size() - 1 || ((o71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View elcVar = new elc(4, 0, null, viewGroup.getContext(), false, false);
                izb.h(gyb.X5, null, elcVar);
                view2 = elcVar;
            } else if (i == 3) {
                view = new cma(viewGroup.getContext(), (ss9) null);
            } else if (i == 4) {
                avb avbVar = new avb(viewGroup.getContext());
                avbVar.k(ki6.M0(2131747557, null), false);
                avbVar.g(-1, gyb.j7);
                izb.h(gyb.X5, null, avbVar);
                view = avbVar;
            }
            return g37.h(view2, view2, -1, -2);
        }
        avb avbVar2 = new avb(viewGroup.getContext());
        avbVar2.o(R.drawable.msg_contact_add, ki6.M0(2131747565, null), true);
        avbVar2.g(gyb.p6, gyb.o6);
        izb.h(gyb.X5, null, avbVar2);
        view = avbVar2;
        view2 = view;
        return g37.h(view2, view2, -1, -2);
    }
}
