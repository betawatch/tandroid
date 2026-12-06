// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cpa extends be9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ oqa r;

    public cpa(oqa oqaVar, Context context) {
        this.r = oqaVar;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new yt9(this, (byte) 3));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        oqa oqaVar = this.r;
        long j = oqaVar.m1;
        return ai3.B(j) ? oqaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User X1;
        return (this.d.isEmpty() || (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) == null || X1.bot || X1.self || ijc.z(X1)) ? false : true;
    }

    @Override // ie9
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

    @Override // ie9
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

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof zn6)) {
                ((zn6) view).b(R.drawable.msg_groups_create, 5, fg6.a0(null, null, 2131751703, ijc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof c29) {
            c29 c29Var = (c29) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            c29Var.z((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            c29Var.M = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        c29 c29Var;
        oqa oqaVar = this.r;
        nvb nvbVar = oqaVar.I1;
        Context context = this.c;
        if (i == 14) {
            c29 c29Var2 = new c29(context, nvbVar);
            c29Var2.F0 = true;
            c29Var = c29Var2;
        } else {
            if (i == 15) {
                qi H = oqa.H(6, oqaVar.m1, nvbVar, context);
                H.setLayoutParams(new qe9(-1, -1));
                return new md9(H);
            }
            if (i != 25) {
                wn4 wn4Var = new wn4(context, nvbVar);
                wn4Var.setIsSingleCell(true);
                wn4Var.x = false;
                wn4Var.setViewType(1);
                c29Var = wn4Var;
            } else {
                zn6 zn6Var = new zn6(context, nvbVar);
                zn6Var.a(svb.v6, svb.u6);
                zn6Var.setTextLeft(ul.C);
                c29Var = zn6Var;
            }
        }
        return ez6.h(c29Var, c29Var, -1, -2);
    }
}
