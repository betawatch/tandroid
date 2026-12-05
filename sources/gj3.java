// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                mdb O1 = rl3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                y17 y17Var = new y17((byte) 10, false);
                y17Var.b = new gj3(rl3Var2, j2, z2, (byte) 1);
                y17Var.c = new gj3(rl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = rl3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = ix2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = rl3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                rl3Var2.T = c41.Y().V(Collections.singletonList(chat), rl3Var2.F3() ? pl.U2(ag6.a0("StoriesMovedToDialogs", null, 2131744356, str)) : pl.U2(ag6.a0("StoriesMovedToContacts", null, 2131744357, ix2.m(15, str, null))), null, y17Var).j();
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
