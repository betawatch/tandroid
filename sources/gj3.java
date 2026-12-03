// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ gj3(rl3 rl3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = rl3Var;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        TLRPC.Chat chat;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var2 = this.b;
                wbb O1 = rl3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                m17 m17Var = new m17((byte) 10, false);
                m17Var.b = new gj3(rl3Var2, j2, z2, (byte) 1);
                m17Var.c = new gj3(rl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = rl3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = ix2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = rl3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                rl3Var2.T = b41.Y().V(Collections.singletonList(chat), rl3Var2.F3() ? ol.T2(of6.a0("StoriesMovedToDialogs", null, 2131744401, str)) : ol.T2(of6.a0("StoriesMovedToContacts", null, 2131744402, ix2.m(15, str, null))), null, m17Var).j();
                break;
            case 1:
                rl3Var.getMessagesController().O1().l0(j, !z, false);
                break;
            default:
                rl3Var.getMessagesController().O1().l0(j, z, true);
                break;
        }
    }
}
