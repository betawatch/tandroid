// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getCommonChats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p0b extends to9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ a2b r;

    public p0b(a2b a2bVar, Context context) {
        this.r = a2bVar;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 14 || i == 25;
    }

    public final void E(long j) {
        e eVar = this.r.k1;
        if (this.e) {
            return;
        }
        TLMethod_messages_getCommonChats tLMethod_messages_getCommonChats = new TLMethod_messages_getCommonChats();
        TLRPC.InputUser r1 = eVar.getMessagesController().r1(F());
        tLMethod_messages_getCommonChats.user_id = r1;
        if (r1 instanceof TLRPC.TL_inputUserEmpty) {
            return;
        }
        tLMethod_messages_getCommonChats.limit = 100;
        tLMethod_messages_getCommonChats.max_id = j;
        this.e = true;
        f();
        this.n = eVar.getConnectionsManager().sendRequest(tLMethod_messages_getCommonChats, new aka(this, (byte) 1));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        a2b a2bVar = this.r;
        long j = a2bVar.c1;
        return km3.B(j) ? a2bVar.k1.getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User a2;
        return (this.d.isEmpty() || (a2 = this.r.k1.getMessagesController().a2(Long.valueOf(F()))) == null || a2.bot || a2.self || uwc.z(a2)) ? false : true;
    }

    @Override // zo9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 1;
        }
        int size = arrayList.size();
        if (arrayList.isEmpty()) {
            return size;
        }
        if (G()) {
            size++;
        }
        return !this.h ? size + 1 : size;
    }

    @Override // zo9
    public final int d(int i) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 15;
        }
        if (G()) {
            if (i == 0) {
                return 25;
            }
            i--;
        }
        return i < arrayList.size() ? 14 : 16;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof vw6)) {
                ((vw6) view).b(R.drawable.msg_groups_create, 5, xo6.a0(null, null, 2131751668, uwc.k(this.r.k1.getMessagesController().a2(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof tc9) {
            tc9 tc9Var = (tc9) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            tc9Var.v((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            tc9Var.P = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        tc9 tc9Var;
        a2b a2bVar = this.r;
        h8c h8cVar = a2bVar.u1;
        Context context = this.c;
        if (i == 14) {
            tc9 tc9Var2 = new tc9(context, h8cVar);
            tc9Var2.I0 = true;
            tc9Var = tc9Var2;
        } else {
            if (i == 15) {
                xj G = a2b.G(6, a2bVar.c1, h8cVar, context);
                G.setLayoutParams(new hp9(-1, -1));
                return new eo9(G);
            }
            if (i != 25) {
                pt4 pt4Var = new pt4(context, h8cVar);
                pt4Var.setIsSingleCell(true);
                pt4Var.x = false;
                pt4Var.setViewType(1);
                tc9Var = pt4Var;
            } else {
                vw6 vw6Var = new vw6(context, h8cVar);
                vw6Var.a(l8c.p6, l8c.o6);
                vw6Var.setTextLeft(cn.C);
                tc9Var = vw6Var;
            }
        }
        return yz6.g(tc9Var, tc9Var, -1, -2);
    }
}
