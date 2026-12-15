// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n71 extends oa {
    public final /* synthetic */ p71 d;

    public n71(p71 p71Var) {
        this.d = p71Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // fg9
    public final int b() {
        return this.d.c.size();
    }

    @Override // fg9
    public final int d(int i) {
        return ((o71) this.d.c.get(i)).a;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        p71 p71Var = this.d;
        ArrayList arrayList = p71Var.c;
        if (((o71) arrayList.get(i)).a == 2) {
            tkc tkcVar = (tkc) bh9Var.a;
            g71 g71Var = ((o71) arrayList.get(i)).c;
            TLObject b2 = p71Var.getMessagesController().b2(g71Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? fi6.M0(2131745541, null) : by2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            tkcVar.setSelfAsSavedMessages(true);
            tkcVar.d(b2, str, i71.f(g71Var.b), i == arrayList.size() - 1 || ((o71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View tkcVar = new tkc(4, 0, null, viewGroup.getContext(), false, false);
                xyb.h(vxb.X5, null, tkcVar);
                view2 = tkcVar;
            } else if (i == 3) {
                view = new wla(viewGroup.getContext(), (ms9) null);
            } else if (i == 4) {
                pub pubVar = new pub(viewGroup.getContext());
                pubVar.k(fi6.M0(2131747557, null), false);
                pubVar.g(-1, vxb.j7);
                xyb.h(vxb.X5, null, pubVar);
                view = pubVar;
            }
            return a37.h(view2, view2, -1, -2);
        }
        pub pubVar2 = new pub(viewGroup.getContext());
        pubVar2.o(R.drawable.msg_contact_add, fi6.M0(2131747565, null), true);
        pubVar2.g(vxb.p6, vxb.o6);
        xyb.h(vxb.X5, null, pubVar2);
        view = pubVar2;
        view2 = view;
        return a37.h(view2, view2, -1, -2);
    }
}
