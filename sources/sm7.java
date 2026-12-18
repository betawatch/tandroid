// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sm7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ r18 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sm7(ep7 ep7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = ep7Var;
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
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                ep7 ep7Var = (ep7) r18Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ep7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    ep7Var.getMessagesStorage().i2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                cm.f3(new dd5((pz7) r18Var, tLObject, (lz7) obj2, this.b, (String) obj, this.c));
                break;
            default:
                cm.f3(new dd5((so8) r18Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                break;
        }
    }

    public /* synthetic */ sm7(pz7 pz7Var, lz7 lz7Var, int i, String str, boolean z) {
        this.d = pz7Var;
        this.e = lz7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ sm7(so8 so8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = so8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
