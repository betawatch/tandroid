// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sma extends sb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ eoa r;

    public sma(eoa eoaVar, Context context) {
        this.r = eoaVar;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
        this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new ru9(this, (byte) 2));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        eoa eoaVar = this.r;
        long j = eoaVar.m1;
        return bh3.B(j) ? eoaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User X1;
        return (this.d.isEmpty() || (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) == null || X1.bot || X1.self || ogc.z(X1)) ? false : true;
    }

    @Override // bc9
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

    @Override // bc9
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

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof pm6)) {
                ((pm6) view).b(R.drawable.msg_groups_create, 5, ve6.a0(null, null, 2131751702, ogc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof tz8) {
            tz8 tz8Var = (tz8) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            tz8Var.y((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            tz8Var.N = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        tz8 tz8Var;
        eoa eoaVar = this.r;
        ysb ysbVar = eoaVar.I1;
        Context context = this.c;
        if (i == 14) {
            tz8Var = new tz8(context, ysbVar);
        } else {
            if (i == 15) {
                bi G = eoa.G(6, eoaVar.m1, ysbVar, context);
                G.setLayoutParams(new kc9(-1, -1));
                return new db9(G);
            }
            if (i != 25) {
                sm4 sm4Var = new sm4(context, ysbVar);
                sm4Var.setIsSingleCell(true);
                sm4Var.x = false;
                sm4Var.setViewType(1);
                tz8Var = sm4Var;
            } else {
                pm6 pm6Var = new pm6(context);
                pm6Var.a(ctb.v6, ctb.u6);
                pm6Var.setTextLeft(gl.C);
                tz8Var = pm6Var;
            }
        }
        return sw6.h(tz8Var, tz8Var, -1, -2);
    }
}
