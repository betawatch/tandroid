// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd6 b;

    public /* synthetic */ td6(wd6 wd6Var, byte b) {
        this.a = b;
        this.b = wd6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wd6 wd6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    yg7.s1(wd6Var.e).X3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                ol.d3(new ow5(this.b, tLObject, tL_error, false, (byte) 14));
                break;
            case 2:
                int i = wd6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        ol.d3(new ud6(wd6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    yg7.s1(i).i4(updates.users, false);
                    yg7.s1(i).b4(updates.chats, false);
                    yg7.s1(i).X3(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    yg7.s1(wd6Var.e).X3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
