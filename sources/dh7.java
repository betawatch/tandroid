// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dh7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ qv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dh7(oj7 oj7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = oj7Var;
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
        qv7 qv7Var = this.d;
        switch (b) {
            case 0:
                oj7 oj7Var = (oj7) qv7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                oj7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    oj7Var.getMessagesStorage().i2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                bm.f3(new p85((pt7) qv7Var, tLObject, (lt7) obj2, this.b, (String) obj, this.c));
                break;
            default:
                bm.f3(new p85((ci8) qv7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                break;
        }
    }

    public /* synthetic */ dh7(pt7 pt7Var, lt7 lt7Var, int i, String str, boolean z) {
        this.d = pt7Var;
        this.e = lt7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ dh7(ci8 ci8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = ci8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
