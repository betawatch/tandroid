// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class db7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ db7(gg7 gg7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        switch (b) {
            case 0:
                gg7 gg7Var = this.b;
                if (jxbVar == null) {
                    xkd xkdVar = (xkd) tLObject;
                    gg7Var.a4(xkdVar.pts, xkdVar.pts_count, j2);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            default:
                gg7 gg7Var2 = this.b;
                if (tLObject != null) {
                    ynd yndVar = (ynd) tLObject;
                    if (!yndVar.dialogs.isEmpty()) {
                        evb evbVar = (evb) yndVar.dialogs.get(0);
                        gmd gmdVar = new gmd();
                        gmdVar.dialogs.addAll(yndVar.dialogs);
                        gmdVar.messages.addAll(yndVar.messages);
                        gmdVar.users.addAll(yndVar.users);
                        gmdVar.chats.addAll(yndVar.chats);
                        gg7Var2.Y3(gmdVar, null, null, evbVar.folder_id, 0, 1, gg7Var2.N4, false, false, false);
                    }
                }
                if (j2 != 0) {
                    gg7Var2.getMessagesStorage().w1(j2);
                }
                gg7Var2.Y0.e(j);
                break;
        }
    }
}
