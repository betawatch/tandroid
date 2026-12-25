// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getCommonChats;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pza extends tn9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ a1b r;

    public pza(a1b a1bVar, Context context) {
        this.r = a1bVar;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 14 || i == 25;
    }

    public final void E(long j) {
        e eVar = this.r.k1;
        if (this.e) {
            return;
        }
        TLMethod_messages_getCommonChats tLMethod_messages_getCommonChats = new TLMethod_messages_getCommonChats();
        TLRPC.InputUser s1 = eVar.getMessagesController().s1(F());
        tLMethod_messages_getCommonChats.user_id = s1;
        if (s1 instanceof TLRPC.TL_inputUserEmpty) {
            return;
        }
        tLMethod_messages_getCommonChats.limit = 100;
        tLMethod_messages_getCommonChats.max_id = j;
        this.e = true;
        f();
        this.n = eVar.getConnectionsManager().sendRequest(tLMethod_messages_getCommonChats, new aja(this, (byte) 1));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        a1b a1bVar = this.r;
        long j = a1bVar.c1;
        return im3.B(j) ? a1bVar.k1.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User b2;
        return (this.d.isEmpty() || (b2 = this.r.k1.getMessagesController().b2(Long.valueOf(F()))) == null || b2.bot || b2.self || lvc.z(b2)) ? false : true;
    }

    @Override // zn9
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

    @Override // zn9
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

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof sw6)) {
                ((sw6) view).b(R.drawable.msg_groups_create, 5, uo6.a0(null, null, 2131751668, lvc.k(this.r.k1.getMessagesController().b2(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof ub9) {
            ub9 ub9Var = (ub9) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            ub9Var.v((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            ub9Var.P = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        ub9 ub9Var;
        a1b a1bVar = this.r;
        z6c z6cVar = a1bVar.u1;
        Context context = this.c;
        if (i == 14) {
            ub9 ub9Var2 = new ub9(context, z6cVar);
            ub9Var2.I0 = true;
            ub9Var = ub9Var2;
        } else {
            if (i == 15) {
                xj G = a1b.G(6, a1bVar.c1, z6cVar, context);
                G.setLayoutParams(new ho9(-1, -1));
                return new en9(G);
            }
            if (i != 25) {
                nt4 nt4Var = new nt4(context, z6cVar);
                nt4Var.setIsSingleCell(true);
                nt4Var.x = false;
                nt4Var.setViewType(1);
                ub9Var = nt4Var;
            } else {
                sw6 sw6Var = new sw6(context, z6cVar);
                sw6Var.a(d7c.p6, d7c.o6);
                sw6Var.setTextLeft(cn.C);
                ub9Var = sw6Var;
            }
        }
        return jz6.h(ub9Var, ub9Var, -1, -2);
    }
}
