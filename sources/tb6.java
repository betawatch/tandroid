// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb6 b;

    public /* synthetic */ tb6(wb6 wb6Var, byte b) {
        this.a = b;
        this.b = wb6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    ye7.t1(wb6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                hm.c3(new gu5(wb6Var, tLObject, tL_error, (byte) 15));
                break;
            case 2:
                int i = wb6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        hm.c3(new ub6(wb6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ye7.t1(i).k4(updates.users, false);
                    ye7.t1(i).d4(updates.chats, false);
                    ye7.t1(i).Z3(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ye7.t1(wb6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
