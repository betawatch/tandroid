// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qi3(bl3 bl3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = bl3Var;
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
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3 bl3Var2 = this.b;
                z8b P1 = bl3Var2.getMessagesController().P1();
                long j2 = this.c;
                boolean z2 = this.d;
                P1.l0(j2, z2, false);
                si2 si2Var = new si2((byte) 12, false);
                si2Var.b = new qi3(bl3Var2, j2, z2, (byte) 1);
                si2Var.c = new qi3(bl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User Y1 = bl3Var2.getMessagesController().Y1(Long.valueOf(j2));
                    str = rw2.m(15, Y1.first_name, null);
                    chat = Y1;
                } else {
                    TLRPC.Chat N0 = bl3Var2.getMessagesController().N0(Long.valueOf(-j2));
                    str = N0.title;
                    chat = N0;
                }
                bl3Var2.T = d41.Y().V(Collections.singletonList(chat), bl3Var2.F3() ? hm.S2(nd6.a0("StoriesMovedToDialogs", null, 2131744383, str)) : hm.S2(nd6.a0("StoriesMovedToContacts", null, 2131744384, rw2.m(15, str, null))), null, si2Var).j();
                break;
            case 1:
                bl3Var.getMessagesController().P1().l0(j, !z, false);
                break;
            default:
                bl3Var.getMessagesController().P1().l0(j, z, true);
                break;
        }
    }
}
