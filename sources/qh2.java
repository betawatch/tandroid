// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qh2(rh2 rh2Var, String str, byte b) {
        this.a = b;
        this.b = rh2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ep1 ep1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                rh2 rh2Var = this.b;
                rh2Var.getClass();
                pl.e3(new qh2(rh2Var, this.c, b));
                break;
            default:
                rh2 rh2Var2 = this.b;
                rh2Var2.n = null;
                sh2 sh2Var = rh2Var2.E;
                TLRPC.Chat chat = sh2Var.n;
                int i = sh2Var.e1;
                ArrayList arrayList = (oe2.T(chat) || sh2Var.r == null) ? null : new ArrayList(sh2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(sh2Var.getContactsController().f0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    rh2Var2.s = false;
                    ep1Var = null;
                } else {
                    ep1Var = new ep1(rh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                rh2Var2.h.h(str, i != 0, false, true, false, false, oe2.T(sh2Var.n) ? sh2Var.N : 0L, false, sh2Var.O, 1, 0L, ep1Var);
                break;
        }
    }
}
