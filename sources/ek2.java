// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ek2(fk2 fk2Var, String str, byte b) {
        this.a = b;
        this.b = fk2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wq1 wq1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                fk2 fk2Var = this.b;
                fk2Var.getClass();
                an.h3(new ek2(fk2Var, this.c, b));
                break;
            default:
                fk2 fk2Var2 = this.b;
                fk2Var2.n = null;
                gk2 gk2Var = fk2Var2.H;
                TLRPC.Chat chat = gk2Var.n;
                int i = gk2Var.h1;
                ArrayList arrayList = (xg2.T(chat) || gk2Var.r == null) ? null : new ArrayList(gk2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(gk2Var.getContactsController().i0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    fk2Var2.s = false;
                    wq1Var = null;
                } else {
                    wq1Var = new wq1(fk2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                fk2Var2.h.h(str, i != 0, false, true, false, false, xg2.T(gk2Var.n) ? gk2Var.Q : 0L, false, gk2Var.R, 1, 0L, wq1Var);
                break;
        }
    }
}
