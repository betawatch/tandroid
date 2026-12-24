// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class bh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh6 b;

    public /* synthetic */ bh6(eh6 eh6Var, byte b) {
        this.a = b;
        this.b = eh6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        eh6 eh6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    pk7.u1(eh6Var.e).b4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                bm.g3(new sz5(this.b, tLObject, tL_error, false, (byte) 18));
                break;
            case 2:
                int i = eh6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        bm.g3(new ch6(eh6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pk7.u1(i).m4(updates.users, false);
                    pk7.u1(i).f4(updates.chats, false);
                    pk7.u1(i).b4(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    pk7.u1(eh6Var.e).b4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
