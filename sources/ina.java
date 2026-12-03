// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ina extends lc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ uoa r;

    public ina(uoa uoaVar, Context context) {
        this.r = uoaVar;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new iv9(this, (byte) 2));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        uoa uoaVar = this.r;
        long j = uoaVar.m1;
        return vh3.B(j) ? uoaVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User X1;
        return (this.d.isEmpty() || (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) == null || X1.bot || X1.self || mhc.z(X1)) ? false : true;
    }

    @Override // sc9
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

    @Override // sc9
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

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof jn6)) {
                ((jn6) view).b(R.drawable.msg_groups_create, 5, qf6.a0(null, null, 2131751702, mhc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof m09) {
            m09 m09Var = (m09) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            m09Var.y((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            m09Var.N = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        m09 m09Var;
        uoa uoaVar = this.r;
        stb stbVar = uoaVar.I1;
        Context context = this.c;
        if (i == 14) {
            m09Var = new m09(context, stbVar);
        } else {
            if (i == 15) {
                ki H = uoa.H(6, uoaVar.m1, stbVar, context);
                H.setLayoutParams(new bd9(-1, -1));
                return new wb9(H);
            }
            if (i != 25) {
                mn4 mn4Var = new mn4(context, stbVar);
                mn4Var.setIsSingleCell(true);
                mn4Var.x = false;
                mn4Var.setViewType(1);
                m09Var = mn4Var;
            } else {
                jn6 jn6Var = new jn6(context);
                jn6Var.a(wtb.v6, wtb.u6);
                jn6Var.setTextLeft(pl.C);
                m09Var = jn6Var;
            }
        }
        return x07.h(m09Var, m09Var, -1, -2);
    }
}
