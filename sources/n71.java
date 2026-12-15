// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class n71 extends oa {
    public final /* synthetic */ p71 d;

    public n71(p71 p71Var) {
        this.d = p71Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // jg9
    public final int b() {
        return this.d.c.size();
    }

    @Override // jg9
    public final int d(int i) {
        return ((o71) this.d.c.get(i)).a;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        p71 p71Var = this.d;
        ArrayList arrayList = p71Var.c;
        if (((o71) arrayList.get(i)).a == 2) {
            clc clcVar = (clc) fh9Var.a;
            g71 g71Var = ((o71) arrayList.get(i)).c;
            TLObject b2 = p71Var.getMessagesController().b2(g71Var.a);
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? ii6.M0(2131745541, null) : by2.m(0, user.first_name, user.last_name);
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            clcVar.setSelfAsSavedMessages(true);
            clcVar.d(b2, str, i71.f(g71Var.b), i == arrayList.size() - 1 || ((o71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View clcVar = new clc(4, 0, null, viewGroup.getContext(), false, false);
                gzb.h(eyb.X5, null, clcVar);
                view2 = clcVar;
            } else if (i == 3) {
                view = new ama(viewGroup.getContext(), (qs9) null);
            } else if (i == 4) {
                yub yubVar = new yub(viewGroup.getContext());
                yubVar.k(ii6.M0(2131747557, null), false);
                yubVar.g(-1, eyb.j7);
                gzb.h(eyb.X5, null, yubVar);
                view = yubVar;
            }
            return e37.h(view2, view2, -1, -2);
        }
        yub yubVar2 = new yub(viewGroup.getContext());
        yubVar2.o(R.drawable.msg_contact_add, ii6.M0(2131747565, null), true);
        yubVar2.g(eyb.p6, eyb.o6);
        gzb.h(eyb.X5, null, yubVar2);
        view = yubVar2;
        view2 = view;
        return e37.h(view2, view2, -1, -2);
    }
}
