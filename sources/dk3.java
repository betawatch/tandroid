// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ dk3(om3 om3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = om3Var;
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
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var2 = this.b;
                yhb Q1 = om3Var2.getMessagesController().Q1();
                long j2 = this.c;
                boolean z2 = this.d;
                Q1.l0(j2, z2, false);
                vj2 vj2Var = new vj2((byte) 11, false);
                vj2Var.b = new dk3(om3Var2, j2, z2, (byte) 1);
                vj2Var.c = new dk3(om3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User Z1 = om3Var2.getMessagesController().Z1(Long.valueOf(j2));
                    str = yx2.m(15, Z1.first_name, null);
                    chat = Z1;
                } else {
                    TLRPC.Chat M0 = om3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                om3Var2.T = j41.Y().V(Collections.singletonList(chat), om3Var2.G3() ? bm.W2(wi6.a0("StoriesMovedToDialogs", null, 2131744239, str)) : bm.W2(wi6.a0("StoriesMovedToContacts", null, 2131744240, yx2.m(15, str, null))), null, vj2Var).j();
                break;
            case 1:
                om3Var.getMessagesController().Q1().l0(j, !z, false);
                break;
            default:
                om3Var.getMessagesController().Q1().l0(j, z, true);
                break;
        }
    }
}
