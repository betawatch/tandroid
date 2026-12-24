// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class k71 extends oa {
    public final /* synthetic */ m71 d;

    public k71(m71 m71Var) {
        this.d = m71Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // gi9
    public final int b() {
        return this.d.c.size();
    }

    @Override // gi9
    public final int d(int i) {
        return ((l71) this.d.c.get(i)).a;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        m71 m71Var = this.d;
        ArrayList arrayList = m71Var.c;
        if (((l71) arrayList.get(i)).a == 2) {
            wnc wncVar = (wnc) cj9Var.a;
            d71 d71Var = ((l71) arrayList.get(i)).c;
            TLObject d2 = m71Var.getMessagesController().d2(d71Var.a);
            String str = null;
            if (d2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) d2;
                str = user.self ? wi6.M0(2131745491, null) : yx2.m(0, user.first_name, user.last_name);
            } else if (d2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) d2).title;
            }
            wncVar.setSelfAsSavedMessages(true);
            wncVar.d(d2, str, f71.f(d71Var.b), i == arrayList.size() - 1 || ((l71) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i != 1) {
            if (i == 2) {
                View wncVar = new wnc(4, 0, null, viewGroup.getContext(), false, false);
                r1c.h(p0c.X5, null, wncVar);
                view2 = wncVar;
            } else if (i == 3) {
                view = new aoa(viewGroup.getContext(), (nu9) null);
            } else if (i == 4) {
                gxb gxbVar = new gxb(viewGroup.getContext());
                gxbVar.k(wi6.M0(2131747508, null), false);
                gxbVar.g(-1, p0c.j7);
                r1c.h(p0c.X5, null, gxbVar);
                view = gxbVar;
            }
            return j47.h(view2, view2, -1, -2);
        }
        gxb gxbVar2 = new gxb(viewGroup.getContext());
        gxbVar2.o(R.drawable.msg_contact_add, wi6.M0(2131747516, null), true);
        gxbVar2.g(p0c.p6, p0c.o6);
        r1c.h(p0c.X5, null, gxbVar2);
        view = gxbVar2;
        view2 = view;
        return j47.h(view2, view2, -1, -2);
    }
}
