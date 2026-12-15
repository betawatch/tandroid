// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ah7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ah7(lj7 lj7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = lj7Var;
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
        nv7 nv7Var = this.d;
        switch (b) {
            case 0:
                lj7 lj7Var = (lj7) nv7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                lj7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    lj7Var.getMessagesStorage().i2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    lj7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                bm.f3(new m85((mt7) nv7Var, tLObject, (it7) obj2, this.b, (String) obj, this.c));
                break;
            default:
                bm.f3(new m85((zh8) nv7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                break;
        }
    }

    public /* synthetic */ ah7(mt7 mt7Var, it7 it7Var, int i, String str, boolean z) {
        this.d = mt7Var;
        this.e = it7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ ah7(zh8 zh8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = zh8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
