// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rpa extends xe9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ era r;

    public rpa(era eraVar, Context context) {
        this.r = eraVar;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        this.n = eVar.getConnectionsManager().sendRequest(tL_messages_getCommonChats, new lu9(this, (byte) 3));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        era eraVar = this.r;
        long j = eraVar.m1;
        return fi3.B(j) ? eraVar.y1.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User X1;
        return (this.d.isEmpty() || (X1 = this.r.y1.getMessagesController().X1(Long.valueOf(F()))) == null || X1.bot || X1.self || rjc.z(X1)) ? false : true;
    }

    @Override // df9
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

    @Override // df9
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

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof fp6)) {
                ((fp6) view).b(R.drawable.msg_groups_create, 5, jh6.a0(null, null, 2131751704, rjc.k(this.r.y1.getMessagesController().X1(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof b39) {
            b39 b39Var = (b39) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            b39Var.x((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            b39Var.M = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        b39 b39Var;
        era eraVar = this.r;
        ewb ewbVar = eraVar.I1;
        Context context = this.c;
        if (i == 14) {
            b39 b39Var2 = new b39(context, ewbVar);
            b39Var2.F0 = true;
            b39Var = b39Var2;
        } else {
            if (i == 15) {
                vi H = era.H(6, eraVar.m1, ewbVar, context);
                H.setLayoutParams(new lf9(-1, -1));
                return new ie9(H);
            }
            if (i != 25) {
                ao4 ao4Var = new ao4(context, ewbVar);
                ao4Var.setIsSingleCell(true);
                ao4Var.x = false;
                ao4Var.setViewType(1);
                b39Var = ao4Var;
            } else {
                fp6 fp6Var = new fp6(context, ewbVar);
                fp6Var.a(jwb.v6, jwb.u6);
                fp6Var.setTextLeft(am.C);
                b39Var = fp6Var;
            }
        }
        return xz6.h(b39Var, b39Var, -1, -2);
    }
}
