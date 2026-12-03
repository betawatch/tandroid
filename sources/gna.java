// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gna extends kc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ toa r;

    public gna(toa toaVar, Context context) {
        this.r = toaVar;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
        this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new hv9(this, (byte) 2));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        toa toaVar = this.r;
        long j = toaVar.m1;
        return uh3.B(j) ? toaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User X1;
        return (this.d.isEmpty() || (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) == null || X1.bot || X1.self || lhc.z(X1)) ? false : true;
    }

    @Override // rc9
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

    @Override // rc9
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

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof hn6)) {
                ((hn6) view).b(R.drawable.msg_groups_create, 5, of6.a0(null, null, 2131751702, lhc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof k09) {
            k09 k09Var = (k09) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            k09Var.y((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            k09Var.N = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        k09 k09Var;
        toa toaVar = this.r;
        rtb rtbVar = toaVar.I1;
        Context context = this.c;
        if (i == 14) {
            k09Var = new k09(context, rtbVar);
        } else {
            if (i == 15) {
                ji G = toa.G(6, toaVar.m1, rtbVar, context);
                G.setLayoutParams(new ad9(-1, -1));
                return new vb9(G);
            }
            if (i != 25) {
                kn4 kn4Var = new kn4(context, rtbVar);
                kn4Var.setIsSingleCell(true);
                kn4Var.x = false;
                kn4Var.setViewType(1);
                k09Var = kn4Var;
            } else {
                hn6 hn6Var = new hn6(context);
                hn6Var.a(wtb.v6, wtb.u6);
                hn6Var.setTextLeft(ol.C);
                k09Var = hn6Var;
            }
        }
        return my6.h(k09Var, k09Var, -1, -2);
    }
}
