// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ pn3(zp3 zp3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = zp3Var;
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
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3 zp3Var2 = this.b;
                npb S1 = zp3Var2.getMessagesController().S1();
                long j2 = this.c;
                boolean z2 = this.d;
                S1.l0(j2, z2, false);
                sa7 sa7Var = new sa7((byte) 10);
                sa7Var.b = new pn3(zp3Var2, j2, z2, (byte) 1);
                sa7Var.c = new pn3(zp3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User b2 = zp3Var2.getMessagesController().b2(Long.valueOf(j2));
                    str = b03.m(15, b2.first_name, null);
                    chat = b2;
                } else {
                    TLRPC.Chat O0 = zp3Var2.getMessagesController().O0(Long.valueOf(-j2));
                    str = O0.title;
                    chat = O0;
                }
                zp3Var2.W = x51.Y().V(Collections.singletonList(chat), zp3Var2.N3() ? an.X2(qo6.a0("StoriesMovedToDialogs", null, 2131744211, str)) : an.X2(qo6.a0("StoriesMovedToContacts", null, 2131744212, b03.m(15, str, null))), null, sa7Var).j();
                break;
            case 1:
                zp3Var.getMessagesController().S1().l0(j, !z, false);
                break;
            default:
                zp3Var.getMessagesController().S1().l0(j, z, true);
                break;
        }
    }
}
