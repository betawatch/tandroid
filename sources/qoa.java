// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qoa extends sd9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ bqa r;

    public qoa(bqa bqaVar, Context context) {
        this.r = bqaVar;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new lt9(this, (byte) 4));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        bqa bqaVar = this.r;
        long j = bqaVar.m1;
        return uh3.B(j) ? bqaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User X1;
        return (this.d.isEmpty() || (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) == null || X1.bot || X1.self || bjc.z(X1)) ? false : true;
    }

    @Override // yd9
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

    @Override // yd9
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

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof tn6)) {
                ((tn6) view).b(R.drawable.msg_groups_create, 5, ag6.a0(null, null, 2131751702, bjc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof t19) {
            t19 t19Var = (t19) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            t19Var.x((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            t19Var.N = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        t19 t19Var;
        bqa bqaVar = this.r;
        hvb hvbVar = bqaVar.I1;
        Context context = this.c;
        if (i == 14) {
            t19Var = new t19(context, hvbVar);
        } else {
            if (i == 15) {
                ki H = bqa.H(6, bqaVar.m1, hvbVar, context);
                H.setLayoutParams(new ge9(-1, -1));
                return new dd9(H);
            }
            if (i != 25) {
                vn4 vn4Var = new vn4(context, hvbVar);
                vn4Var.setIsSingleCell(true);
                vn4Var.x = false;
                vn4Var.setViewType(1);
                t19Var = vn4Var;
            } else {
                tn6 tn6Var = new tn6(context);
                tn6Var.a(lvb.v6, lvb.u6);
                tn6Var.setTextLeft(pl.C);
                t19Var = tn6Var;
            }
        }
        return wx6.h(t19Var, t19Var, -1, -2);
    }
}
