// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cc6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc6 b;

    public /* synthetic */ cc6(fc6 fc6Var, byte b) {
        this.a = b;
        this.b = fc6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fc6 fc6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    ef7.s1(fc6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                hl.d3(new ou5(fc6Var, tLObject, tL_error, (byte) 15));
                break;
            case 2:
                int i = fc6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        hl.d3(new dc6(fc6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ef7.s1(i).j4(updates.users, false);
                    ef7.s1(i).c4(updates.chats, false);
                    ef7.s1(i).Y3(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ef7.s1(fc6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
