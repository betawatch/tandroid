// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd6 b;

    public /* synthetic */ ud6(xd6 xd6Var, byte b) {
        this.a = b;
        this.b = xd6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    zg7.s1(xd6Var.e).X3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                ol.d3(new pw5(this.b, tLObject, tL_error, false, (byte) 14));
                break;
            case 2:
                int i = xd6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        ol.d3(new vd6(xd6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    zg7.s1(i).i4(updates.users, false);
                    zg7.s1(i).b4(updates.chats, false);
                    zg7.s1(i).X3(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    zg7.s1(xd6Var.e).X3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
