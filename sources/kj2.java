// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ kj2(lj2 lj2Var, String str, byte b) {
        this.a = b;
        this.b = lj2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eq1 eq1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                lj2 lj2Var = this.b;
                lj2Var.getClass();
                cm.f3(new kj2(lj2Var, this.c, b));
                break;
            default:
                lj2 lj2Var2 = this.b;
                lj2Var2.n = null;
                mj2 mj2Var = lj2Var2.H;
                TLRPC.Chat chat = mj2Var.n;
                int i = mj2Var.h1;
                ArrayList arrayList = (dg2.T(chat) || mj2Var.r == null) ? null : new ArrayList(mj2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(mj2Var.getContactsController().i0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    lj2Var2.s = false;
                    eq1Var = null;
                } else {
                    eq1Var = new eq1(lj2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                lj2Var2.h.h(str, i != 0, false, true, false, false, dg2.T(mj2Var.n) ? mj2Var.Q : 0L, false, mj2Var.R, 1, 0L, eq1Var);
                break;
        }
    }
}
