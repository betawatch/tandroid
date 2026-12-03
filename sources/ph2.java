// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ph2(qh2 qh2Var, String str, byte b) {
        this.a = b;
        this.b = qh2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cp1 cp1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                qh2 qh2Var = this.b;
                qh2Var.getClass();
                ol.d3(new ph2(qh2Var, this.c, b));
                break;
            default:
                qh2 qh2Var2 = this.b;
                qh2Var2.n = null;
                rh2 rh2Var = qh2Var2.E;
                TLRPC.Chat chat = rh2Var.n;
                int i = rh2Var.e1;
                ArrayList arrayList = (ne2.T(chat) || rh2Var.r == null) ? null : new ArrayList(rh2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(rh2Var.getContactsController().f0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    qh2Var2.s = false;
                    cp1Var = null;
                } else {
                    cp1Var = new cp1(qh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                qh2Var2.h.h(str, i != 0, false, true, false, false, ne2.T(rh2Var.n) ? rh2Var.N : 0L, false, rh2Var.O, 1, 0L, cp1Var);
                break;
        }
    }
}
