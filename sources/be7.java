// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ jr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ be7(fg7 fg7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = fg7Var;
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
        jr7 jr7Var = this.d;
        switch (b) {
            case 0:
                fg7 fg7Var = (fg7) jr7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                fg7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    fg7Var.getMessagesStorage().e2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                gl.d3(new g55((e) jr7Var, obj2, this.b, obj, this.c, tLObject, (byte) 1));
                break;
            default:
                gl.d3(new g55((e) jr7Var, obj2, this.b, (Object) tLObject, this.c, (TLObject) obj, (byte) 2));
                break;
        }
    }

    public /* synthetic */ be7(gq7 gq7Var, dq7 dq7Var, int i, String str, boolean z) {
        this.d = gq7Var;
        this.e = dq7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ be7(td8 td8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = td8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
