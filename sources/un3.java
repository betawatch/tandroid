// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class un3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ un3(eq3 eq3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = eq3Var;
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
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3 eq3Var2 = this.b;
                uob S1 = eq3Var2.getMessagesController().S1();
                long j2 = this.c;
                boolean z2 = this.d;
                S1.l0(j2, z2, false);
                la7 la7Var = new la7((byte) 10);
                la7Var.b = new un3(eq3Var2, j2, z2, (byte) 1);
                la7Var.c = new un3(eq3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User b2 = eq3Var2.getMessagesController().b2(Long.valueOf(j2));
                    str = h03.m(15, b2.first_name, null);
                    chat = b2;
                } else {
                    TLRPC.Chat O0 = eq3Var2.getMessagesController().O0(Long.valueOf(-j2));
                    str = O0.title;
                    chat = O0;
                }
                eq3Var2.W = b61.Y().V(Collections.singletonList(chat), eq3Var2.N3() ? cn.W2(uo6.a0("StoriesMovedToDialogs", null, 2131744211, str)) : cn.W2(uo6.a0("StoriesMovedToContacts", null, 2131744212, h03.m(15, str, null))), null, la7Var).j();
                break;
            case 1:
                eq3Var.getMessagesController().S1().l0(j, !z, false);
                break;
            default:
                eq3Var.getMessagesController().S1().l0(j, z, true);
                break;
        }
    }
}
