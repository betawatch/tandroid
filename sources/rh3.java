// default package

import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ rh3(dk3 dk3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = dk3Var;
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
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var2 = this.b;
                s8b O1 = dk3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                uy6 uy6Var = new uy6((byte) 10, false);
                uy6Var.b = new rh3(dk3Var2, j2, z2, (byte) 1);
                uy6Var.c = new rh3(dk3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = dk3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = uv2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = dk3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                dk3Var2.T = e31.Y().V(Collections.singletonList(chat), dk3Var2.E3() ? gl.T2(sc6.a0("StoriesMovedToDialogs", null, 2131744407, str)) : gl.T2(sc6.a0("StoriesMovedToContacts", null, 2131744408, uv2.m(15, str, null))), null, uy6Var).j();
                break;
            case 1:
                dk3Var.getMessagesController().O1().l0(j, !z, false);
                break;
            default:
                dk3Var.getMessagesController().O1().l0(j, z, true);
                break;
        }
    }
}
