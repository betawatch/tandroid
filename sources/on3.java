// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ on3(yp3 yp3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = yp3Var;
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
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                yp3 yp3Var2 = this.b;
                nob S1 = yp3Var2.getMessagesController().S1();
                long j2 = this.c;
                boolean z2 = this.d;
                S1.l0(j2, z2, false);
                ea7 ea7Var = new ea7((byte) 10);
                ea7Var.b = new on3(yp3Var2, j2, z2, (byte) 1);
                ea7Var.c = new on3(yp3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User b2 = yp3Var2.getMessagesController().b2(Long.valueOf(j2));
                    str = a03.m(15, b2.first_name, null);
                    chat = b2;
                } else {
                    TLRPC.Chat O0 = yp3Var2.getMessagesController().O0(Long.valueOf(-j2));
                    str = O0.title;
                    chat = O0;
                }
                yp3Var2.W = w51.Y().V(Collections.singletonList(chat), yp3Var2.N3() ? an.X2(oo6.a0("StoriesMovedToDialogs", null, 2131744211, str)) : an.X2(oo6.a0("StoriesMovedToContacts", null, 2131744212, a03.m(15, str, null))), null, ea7Var).j();
                break;
            case 1:
                yp3Var.getMessagesController().S1().l0(j, !z, false);
                break;
            default:
                yp3Var.getMessagesController().S1().l0(j, z, true);
                break;
        }
    }
}
