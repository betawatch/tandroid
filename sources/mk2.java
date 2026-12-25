// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mk2(nk2 nk2Var, String str, byte b) {
        this.a = b;
        this.b = nk2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        br1 br1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                nk2 nk2Var = this.b;
                nk2Var.getClass();
                cn.g3(new mk2(nk2Var, this.c, b));
                break;
            default:
                nk2 nk2Var2 = this.b;
                nk2Var2.n = null;
                ok2 ok2Var = nk2Var2.H;
                TLRPC.Chat chat = ok2Var.n;
                int i = ok2Var.h1;
                ArrayList arrayList = (fh2.T(chat) || ok2Var.r == null) ? null : new ArrayList(ok2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(ok2Var.getContactsController().i0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    nk2Var2.s = false;
                    br1Var = null;
                } else {
                    br1Var = new br1(nk2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                nk2Var2.h.h(str, i != 0, false, true, false, false, fh2.T(ok2Var.n) ? ok2Var.Q : 0L, false, ok2Var.R, 1, 0L, br1Var);
                break;
        }
    }
}
