// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg6 b;

    public /* synthetic */ mg6(pg6 pg6Var, byte b) {
        this.a = b;
        this.b = pg6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    lj7.s1(pg6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                bm.f3(new rz5(pg6Var, tLObject, tL_error, (byte) 16));
                break;
            case 2:
                int i = pg6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        bm.f3(new ng6(pg6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    lj7.s1(i).k4(updates.users, false);
                    lj7.s1(i).d4(updates.chats, false);
                    lj7.s1(i).Z3(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    lj7.s1(pg6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
