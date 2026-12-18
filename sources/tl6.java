// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl6 b;

    public /* synthetic */ tl6(wl6 wl6Var, byte b) {
        this.a = b;
        this.b = wl6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wl6 wl6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    ep7.s1(wl6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                cm.f3(new t46(this.b, tLObject, tL_error, false, (byte) 17));
                break;
            case 2:
                int i = wl6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        cm.f3(new ul6(wl6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ep7.s1(i).k4(updates.users, false);
                    ep7.s1(i).d4(updates.chats, false);
                    ep7.s1(i).Z3(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ep7.s1(wl6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
