// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ek3(om3 om3Var, long j, boolean z, byte b) {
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
                egb O1 = om3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                x37 x37Var = new x37((byte) 9, false);
                x37Var.b = new ek3(om3Var2, j2, z2, (byte) 1);
                x37Var.c = new ek3(om3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = om3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = by2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = om3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                om3Var2.T = m41.Y().V(Collections.singletonList(chat), om3Var2.G3() ? bm.V2(ki6.a0("StoriesMovedToDialogs", null, 2131744318, str)) : bm.V2(ki6.a0("StoriesMovedToContacts", null, 2131744319, by2.m(15, str, null))), null, x37Var).j();
                break;
            case 1:
                om3Var.getMessagesController().O1().l0(j, !z, false);
                break;
            default:
                om3Var.getMessagesController().O1().l0(j, z, true);
                break;
        }
    }
}
