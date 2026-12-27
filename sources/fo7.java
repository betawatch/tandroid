// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ a38 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fo7(kq7 kq7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.e = kq7Var;
        this.b = i;
        this.f = chat;
        this.d = user;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        a38 a38Var = this.e;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) a38Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                kq7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    kq7Var.getMessagesStorage().j2(chat != null ? -chat.id : this.d.id, arrayList, !this.c, -1, 0, false, null);
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                an.h3(new fe5((bq8) a38Var, (String) obj, this.b, tLObject, this.c, this.d));
                break;
        }
    }

    public /* synthetic */ fo7(bq8 bq8Var, String str, int i, boolean z, TLRPC.User user) {
        this.e = bq8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = user;
    }
}
