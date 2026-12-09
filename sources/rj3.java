// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ rj3(bm3 bm3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = bm3Var;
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
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var2 = this.b;
                reb O1 = bm3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                i37 i37Var = new i37((byte) 9, false);
                i37Var.b = new rj3(bm3Var2, j2, z2, (byte) 1);
                i37Var.c = new rj3(bm3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = bm3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = sx2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = bm3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                bm3Var2.T = m41.Y().V(Collections.singletonList(chat), bm3Var2.F3() ? bm.V2(kh6.a0("StoriesMovedToDialogs", null, 2131744348, str)) : bm.V2(kh6.a0("StoriesMovedToContacts", null, 2131744349, sx2.m(15, str, null))), null, i37Var).j();
                break;
            case 1:
                bm3Var.getMessagesController().O1().l0(j, !z, false);
                break;
            default:
                bm3Var.getMessagesController().O1().l0(j, z, true);
                break;
        }
    }
}
