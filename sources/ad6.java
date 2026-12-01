// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ad6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd6 b;

    public /* synthetic */ ad6(dd6 dd6Var, byte b) {
        this.a = b;
        this.b = dd6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        dd6 dd6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    fg7.s1(dd6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                gl.d3(new vv5(this.b, tLObject, tL_error, false, (byte) 14));
                break;
            case 2:
                int i = dd6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        gl.d3(new bd6(dd6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(i).j4(updates.users, false);
                    fg7.s1(i).c4(updates.chats, false);
                    fg7.s1(i).Y3(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    fg7.s1(dd6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
