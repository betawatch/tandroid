// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ mj3(xl3 xl3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = xl3Var;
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
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3 xl3Var2 = this.b;
                vdb O1 = xl3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                e27 e27Var = new e27((byte) 9, false);
                e27Var.b = new mj3(xl3Var2, j2, z2, (byte) 1);
                e27Var.c = new mj3(xl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = xl3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = nx2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = xl3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                xl3Var2.T = h41.Y().V(Collections.singletonList(chat), xl3Var2.F3() ? ul.U2(fg6.a0("StoriesMovedToDialogs", null, 2131744357, str)) : ul.U2(fg6.a0("StoriesMovedToContacts", null, 2131744358, nx2.m(15, str, null))), null, e27Var).j();
                break;
            case 1:
                xl3Var.getMessagesController().O1().l0(j, !z, false);
                break;
            default:
                xl3Var.getMessagesController().O1().l0(j, z, true);
                break;
        }
    }
}
