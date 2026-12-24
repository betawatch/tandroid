// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ok2(pk2 pk2Var, String str, byte b) {
        this.a = b;
        this.b = pk2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dr1 dr1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                pk2 pk2Var = this.b;
                pk2Var.getClass();
                cn.g3(new ok2(pk2Var, this.c, b));
                break;
            default:
                pk2 pk2Var2 = this.b;
                pk2Var2.n = null;
                qk2 qk2Var = pk2Var2.H;
                TLRPC.Chat chat = qk2Var.n;
                int i = qk2Var.h1;
                ArrayList arrayList = (hh2.T(chat) || qk2Var.r == null) ? null : new ArrayList(qk2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(qk2Var.getContactsController().i0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    pk2Var2.s = false;
                    dr1Var = null;
                } else {
                    dr1Var = new dr1(pk2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                pk2Var2.h.h(str, i != 0, false, true, false, false, hh2.T(qk2Var.n) ? qk2Var.Q : 0L, false, qk2Var.R, 1, 0L, dr1Var);
                break;
        }
    }
}
