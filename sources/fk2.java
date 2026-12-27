// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fk2(gk2 gk2Var, String str, byte b) {
        this.a = b;
        this.b = gk2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xq1 xq1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                gk2 gk2Var = this.b;
                gk2Var.getClass();
                an.h3(new fk2(gk2Var, this.c, b));
                break;
            default:
                gk2 gk2Var2 = this.b;
                gk2Var2.n = null;
                hk2 hk2Var = gk2Var2.H;
                TLRPC.Chat chat = hk2Var.n;
                int i = hk2Var.h1;
                ArrayList arrayList = (yg2.T(chat) || hk2Var.r == null) ? null : new ArrayList(hk2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(hk2Var.getContactsController().i0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    gk2Var2.s = false;
                    xq1Var = null;
                } else {
                    xq1Var = new xq1(gk2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                gk2Var2.h.h(str, i != 0, false, true, false, false, yg2.T(hk2Var.n) ? hk2Var.Q : 0L, false, hk2Var.R, 1, 0L, xq1Var);
                break;
        }
    }
}
