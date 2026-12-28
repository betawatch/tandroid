// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class be7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ be7(gj7 gj7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gj7Var;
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
                gj7 gj7Var = this.b;
                if (tL_error == null) {
                    x9d x9dVar = (x9d) tLObject;
                    gj7Var.c4(x9dVar.pts, x9dVar.pts_count, j2);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            default:
                gj7 gj7Var2 = this.b;
                if (tLObject != null) {
                    vcd vcdVar = (vcd) tLObject;
                    if (!vcdVar.dialogs.isEmpty()) {
                        iyb iybVar = (iyb) vcdVar.dialogs.get(0);
                        fbd fbdVar = new fbd();
                        fbdVar.dialogs.addAll(vcdVar.dialogs);
                        fbdVar.messages.addAll(vcdVar.messages);
                        fbdVar.users.addAll(vcdVar.users);
                        fbdVar.chats.addAll(vcdVar.chats);
                        gj7Var2.a4(fbdVar, null, null, iybVar.folder_id, 0, 1, gj7Var2.N4, false, false, false);
                    }
                }
                if (j2 != 0) {
                    gj7Var2.getMessagesStorage().v1(j2);
                }
                gj7Var2.Y0.e(j);
                break;
        }
    }
}
