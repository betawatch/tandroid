// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ uh2(vh2 vh2Var, String str, byte b) {
        this.a = b;
        this.b = vh2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jp1 jp1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                vh2 vh2Var = this.b;
                vh2Var.getClass();
                ul.e3(new uh2(vh2Var, this.c, b));
                break;
            default:
                vh2 vh2Var2 = this.b;
                vh2Var2.n = null;
                wh2 wh2Var = vh2Var2.E;
                TLRPC.Chat chat = wh2Var.n;
                int i = wh2Var.e1;
                ArrayList arrayList = (se2.T(chat) || wh2Var.r == null) ? null : new ArrayList(wh2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(wh2Var.getContactsController().f0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    vh2Var2.s = false;
                    jp1Var = null;
                } else {
                    jp1Var = new jp1(vh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                vh2Var2.h.h(str, i != 0, false, true, false, false, se2.T(wh2Var.n) ? wh2Var.N : 0L, false, wh2Var.O, 1, 0L, jp1Var);
                break;
        }
    }
}
