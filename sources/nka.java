// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nka extends t99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ zla r;

    public nka(zla zlaVar, Context context) {
        this.r = zlaVar;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 14 || i == 25;
    }

    public final void E(long j) {
        e eVar = this.r.y1;
        if (this.e) {
            return;
        }
        TLRPC.TL_messages_getCommonChats tL_messages_getCommonChats = new TLRPC.TL_messages_getCommonChats();
        TLRPC.InputUser p1 = eVar.getMessagesController().p1(F());
        tL_messages_getCommonChats.user_id = p1;
        if (p1 instanceof TLRPC.TL_inputUserEmpty) {
            return;
        }
        tL_messages_getCommonChats.limit = 100;
        tL_messages_getCommonChats.max_id = j;
        this.e = true;
        f();
        this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new qs9(this, (byte) 2));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        zla zlaVar = this.r;
        long j = zlaVar.m1;
        return fh3.B(j) ? zlaVar.y1.getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User Y1;
        return (this.d.isEmpty() || (Y1 = this.r.y1.getMessagesController().Y1(Long.valueOf(F()))) == null || Y1.bot || Y1.self || nec.z(Y1)) ? false : true;
    }

    @Override // aa9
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

    @Override // aa9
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

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof il6)) {
                ((il6) view).b(R.drawable.msg_groups_create, 5, nd6.a0(null, null, 2131751678, nec.k(this.r.y1.getMessagesController().Y1(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof rx8) {
            rx8 rx8Var = (rx8) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            rx8Var.z((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            rx8Var.N = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        rx8 rx8Var;
        zla zlaVar = this.r;
        wqb wqbVar = zlaVar.I1;
        Context context = this.c;
        if (i == 14) {
            rx8Var = new rx8(context, wqbVar);
        } else {
            if (i == 15) {
                cj G = zla.G(6, zlaVar.m1, wqbVar, context);
                G.setLayoutParams(new ja9(-1, -1));
                return new e99(G);
            }
            if (i != 25) {
                xl4 xl4Var = new xl4(context, wqbVar);
                xl4Var.setIsSingleCell(true);
                xl4Var.x = false;
                xl4Var.setViewType(1);
                rx8Var = xl4Var;
            } else {
                il6 il6Var = new il6(context);
                il6Var.a(brb.v6, brb.u6);
                il6Var.setTextLeft(hm.C);
                rx8Var = il6Var;
            }
        }
        return ow6.h(rx8Var, rx8Var, -1, -2);
    }
}
