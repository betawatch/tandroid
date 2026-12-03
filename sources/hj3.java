// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ hj3(sl3 sl3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = sl3Var;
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
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3 sl3Var2 = this.b;
                xbb O1 = sl3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                o17 o17Var = new o17((byte) 10, false);
                o17Var.b = new hj3(sl3Var2, j2, z2, (byte) 1);
                o17Var.c = new hj3(sl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = sl3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = jx2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = sl3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                sl3Var2.T = c41.Y().V(Collections.singletonList(chat), sl3Var2.F3() ? pl.U2(qf6.a0("StoriesMovedToDialogs", null, 2131744399, str)) : pl.U2(qf6.a0("StoriesMovedToContacts", null, 2131744400, jx2.m(15, str, null))), null, o17Var).j();
                break;
            case 1:
                sl3Var.getMessagesController().O1().l0(j, !z, false);
                break;
            default:
                sl3Var.getMessagesController().O1().l0(j, z, true);
                break;
        }
    }
}
