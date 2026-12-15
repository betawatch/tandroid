// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dra extends cg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ qsa r;

    public dra(qsa qsaVar, Context context) {
        this.r = qsaVar;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 14 || i == 25;
    }

    public final void E(long j) {
        e eVar = this.r.y1;
        if (this.e) {
            return;
        }
        TLRPC.TL_messages_getCommonChats tL_messages_getCommonChats = new TLRPC.TL_messages_getCommonChats();
        TLRPC.InputUser o1 = eVar.getMessagesController().o1(F());
        tL_messages_getCommonChats.user_id = o1;
        if (o1 instanceof TLRPC.TL_inputUserEmpty) {
            return;
        }
        tL_messages_getCommonChats.limit = 100;
        tL_messages_getCommonChats.max_id = j;
        this.e = true;
        f();
        this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new uv9(this, (byte) 3));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        qsa qsaVar = this.r;
        long j = qsaVar.m1;
        return si3.B(j) ? qsaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User X1;
        return (this.d.isEmpty() || (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) == null || X1.bot || X1.self || rlc.z(X1)) ? false : true;
    }

    @Override // ig9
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

    @Override // ig9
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

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof bq6)) {
                ((bq6) view).b(R.drawable.msg_groups_create, 5, hi6.a0(null, null, 2131751704, rlc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof g49) {
            g49 g49Var = (g49) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            g49Var.z((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            g49Var.M = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        g49 g49Var;
        qsa qsaVar = this.r;
        yxb yxbVar = qsaVar.I1;
        Context context = this.c;
        if (i == 14) {
            g49 g49Var2 = new g49(context, yxbVar);
            g49Var2.F0 = true;
            g49Var = g49Var2;
        } else {
            if (i == 15) {
                wi H = qsa.H(6, qsaVar.m1, yxbVar, context);
                H.setLayoutParams(new qg9(-1, -1));
                return new nf9(H);
            }
            if (i != 25) {
                qo4 qo4Var = new qo4(context, yxbVar);
                qo4Var.setIsSingleCell(true);
                qo4Var.x = false;
                qo4Var.setViewType(1);
                g49Var = qo4Var;
            } else {
                bq6 bq6Var = new bq6(context, yxbVar);
                bq6Var.a(cyb.p6, cyb.o6);
                bq6Var.setTextLeft(bm.C);
                g49Var = bq6Var;
            }
        }
        return d37.h(g49Var, g49Var, -1, -2);
    }
}
