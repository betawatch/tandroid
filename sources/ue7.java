// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ as7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ue7(zg7 zg7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = zg7Var;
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
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                zg7 zg7Var = (zg7) as7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                zg7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    zg7Var.getMessagesStorage().e2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                ol.d3(new a65((e) as7Var, obj2, this.b, obj, this.c, tLObject, (byte) 1));
                break;
            default:
                ol.d3(new a65((e) as7Var, obj2, this.b, (Object) tLObject, this.c, (TLObject) obj, (byte) 2));
                break;
        }
    }

    public /* synthetic */ ue7(xq7 xq7Var, uq7 uq7Var, int i, String str, boolean z) {
        this.d = xq7Var;
        this.e = uq7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ ue7(ke8 ke8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = ke8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
