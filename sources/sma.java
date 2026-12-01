// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class sma extends tb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ foa r;

    public sma(foa foaVar, Context context) {
        this.r = foaVar;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new su9(this, (byte) 2));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        foa foaVar = this.r;
        long j = foaVar.m1;
        return bh3.B(j) ? foaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User X1;
        return (this.d.isEmpty() || (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) == null || X1.bot || X1.self || rgc.z(X1)) ? false : true;
    }

    @Override // cc9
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

    @Override // cc9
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

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof om6)) {
                ((om6) view).b(R.drawable.msg_groups_create, 5, ue6.a0(null, null, 2131751702, rgc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof uz8) {
            uz8 uz8Var = (uz8) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            uz8Var.y((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            uz8Var.N = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        uz8 uz8Var;
        foa foaVar = this.r;
        atb atbVar = foaVar.I1;
        Context context = this.c;
        if (i == 14) {
            uz8Var = new uz8(context, atbVar);
        } else {
            if (i == 15) {
                bi G = foa.G(6, foaVar.m1, atbVar, context);
                G.setLayoutParams(new lc9(-1, -1));
                return new eb9(G);
            }
            if (i != 25) {
                rm4 rm4Var = new rm4(context, atbVar);
                rm4Var.setIsSingleCell(true);
                rm4Var.x = false;
                rm4Var.setViewType(1);
                uz8Var = rm4Var;
            } else {
                om6 om6Var = new om6(context);
                om6Var.a(etb.v6, etb.u6);
                om6Var.setTextLeft(gl.C);
                uz8Var = om6Var;
            }
        }
        return rw6.h(uz8Var, uz8Var, -1, -2);
    }
}
