// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kp7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ uc7(ye7 ye7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = ye7Var;
        this.b = i;
        this.e = chat;
        this.f = user;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                ye7 ye7Var = (ye7) kp7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ye7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    ye7Var.getMessagesStorage().e2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                hm.c3(new j45((e) kp7Var, obj2, this.b, obj, this.c, tLObject, (byte) 1));
                break;
            default:
                hm.c3(new j45((e) kp7Var, obj2, this.b, (Object) tLObject, this.c, (TLObject) obj, (byte) 2));
                break;
        }
    }

    public /* synthetic */ uc7(qo7 qo7Var, oo7 oo7Var, int i, String str, boolean z) {
        this.d = qo7Var;
        this.e = oo7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ uc7(sb8 sb8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = sb8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
