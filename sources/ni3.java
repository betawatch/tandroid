// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ni3(yk3 yk3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = yk3Var;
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
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var2 = this.b;
                dbb O1 = yk3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                u07 u07Var = new u07((byte) 10, false);
                u07Var.b = new ni3(yk3Var2, j2, z2, (byte) 1);
                u07Var.c = new ni3(yk3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = yk3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = pw2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = yk3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                yk3Var2.T = p31.Y().V(Collections.singletonList(chat), yk3Var2.E3() ? gl.T2(ve6.a0("StoriesMovedToDialogs", null, 2131744407, str)) : gl.T2(ve6.a0("StoriesMovedToContacts", null, 2131744408, pw2.m(15, str, null))), null, u07Var).j();
                break;
            case 1:
                yk3Var.getMessagesController().O1().l0(j, !z, false);
                break;
            default:
                yk3Var.getMessagesController().O1().l0(j, z, true);
                break;
        }
    }
}
