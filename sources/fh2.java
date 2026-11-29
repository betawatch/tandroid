// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fh2(gh2 gh2Var, String str, byte b) {
        this.a = b;
        this.b = gh2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bp1 bp1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                gh2 gh2Var = this.b;
                gh2Var.getClass();
                hm.c3(new fh2(gh2Var, this.c, b));
                break;
            default:
                gh2 gh2Var2 = this.b;
                gh2Var2.n = null;
                hh2 hh2Var = gh2Var2.E;
                TLRPC.Chat chat = hh2Var.n;
                int i = hh2Var.e1;
                ArrayList arrayList = (de2.T(chat) || hh2Var.r == null) ? null : new ArrayList(hh2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(hh2Var.getContactsController().f0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    gh2Var2.s = false;
                    bp1Var = null;
                } else {
                    bp1Var = new bp1(gh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                gh2Var2.h.h(str, i != 0, false, true, false, false, de2.T(hh2Var.n) ? hh2Var.N : 0L, false, hh2Var.O, 1, 0L, bp1Var);
                break;
        }
    }
}
