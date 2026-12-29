// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class if7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ if7(mk7 mk7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        switch (b) {
            case 0:
                mk7 mk7Var = this.b;
                if (tL_error == null) {
                    rcd rcdVar = (rcd) tLObject;
                    mk7Var.a4(rcdVar.pts, rcdVar.pts_count, j2);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            default:
                mk7 mk7Var2 = this.b;
                if (tLObject != null) {
                    ofd ofdVar = (ofd) tLObject;
                    if (!ofdVar.dialogs.isEmpty()) {
                        q0c q0cVar = (q0c) ofdVar.dialogs.get(0);
                        zdd zddVar = new zdd();
                        zddVar.dialogs.addAll(ofdVar.dialogs);
                        zddVar.messages.addAll(ofdVar.messages);
                        zddVar.users.addAll(ofdVar.users);
                        zddVar.chats.addAll(ofdVar.chats);
                        mk7Var2.Y3(zddVar, null, null, q0cVar.folder_id, 0, 1, mk7Var2.N4, false, false, false);
                    }
                }
                if (j2 != 0) {
                    mk7Var2.getMessagesStorage().w1(j2);
                }
                mk7Var2.Y0.e(j);
                break;
        }
    }
}
