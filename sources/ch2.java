// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ch2(dh2 dh2Var, String str, byte b) {
        this.a = b;
        this.b = dh2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        po1 po1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                dh2 dh2Var = this.b;
                dh2Var.getClass();
                gl.d3(new ch2(dh2Var, this.c, b));
                break;
            default:
                dh2 dh2Var2 = this.b;
                dh2Var2.n = null;
                eh2 eh2Var = dh2Var2.E;
                TLRPC.Chat chat = eh2Var.n;
                int i = eh2Var.e1;
                ArrayList arrayList = (ae2.T(chat) || eh2Var.r == null) ? null : new ArrayList(eh2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(eh2Var.getContactsController().f0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    dh2Var2.s = false;
                    po1Var = null;
                } else {
                    po1Var = new po1(dh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                dh2Var2.h.h(str, i != 0, false, true, false, false, ae2.T(eh2Var.n) ? eh2Var.N : 0L, false, eh2Var.O, 1, 0L, po1Var);
                break;
        }
    }
}
