// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn6 b;

    public /* synthetic */ cn6(fn6 fn6Var, byte b) {
        this.a = b;
        this.b = fn6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fn6 fn6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    pq7.v1(fn6Var.e).d4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                cn.g3(new k56(fn6Var, tLObject, tL_error, (byte) 19));
                break;
            case 2:
                int i = fn6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        cn.g3(new dn6(fn6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pq7.v1(i).o4(updates.users, false);
                    pq7.v1(i).h4(updates.chats, false);
                    pq7.v1(i).d4(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    pq7.v1(fn6Var.e).d4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
