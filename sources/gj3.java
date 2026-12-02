// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                xbb O1 = rl3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                n17 n17Var = new n17((byte) 10, false);
                n17Var.b = new gj3(rl3Var2, j2, z2, (byte) 1);
                n17Var.c = new gj3(rl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = rl3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = ix2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = rl3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                rl3Var2.T = b41.Y().V(Collections.singletonList(chat), rl3Var2.F3() ? ol.T2(pf6.a0("StoriesMovedToDialogs", null, 2131744401, str)) : ol.T2(pf6.a0("StoriesMovedToContacts", null, 2131744402, ix2.m(15, str, null))), null, n17Var).j();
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
