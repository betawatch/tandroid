// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ zr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ te7(yg7 yg7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = yg7Var;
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
        zr7 zr7Var = this.d;
        switch (b) {
            case 0:
                yg7 yg7Var = (yg7) zr7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                yg7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    yg7Var.getMessagesStorage().e2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                ol.d3(new z55((e) zr7Var, obj2, this.b, obj, this.c, tLObject, (byte) 1));
                break;
            default:
                ol.d3(new z55((e) zr7Var, obj2, this.b, (Object) tLObject, this.c, (TLObject) obj, (byte) 2));
                break;
        }
    }

    public /* synthetic */ te7(wq7 wq7Var, tq7 tq7Var, int i, String str, boolean z) {
        this.d = wq7Var;
        this.e = tq7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ te7(je8 je8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = je8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
