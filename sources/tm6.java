// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class tm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm6 b;

    public /* synthetic */ tm6(wm6 wm6Var, byte b) {
        this.a = b;
        this.b = wm6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wm6 wm6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    wp7.w1(wm6Var.e).f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                an.h3(new a56(wm6Var, tLObject, tL_error, (byte) 19));
                break;
            case 2:
                int i = wm6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        an.h3(new um6(wm6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    wp7.w1(i).q4(updates.users, false);
                    wp7.w1(i).j4(updates.chats, false);
                    wp7.w1(i).f4(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    wp7.w1(wm6Var.e).f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
