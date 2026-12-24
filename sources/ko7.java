// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ f38 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ko7(pq7 pq7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.e = pq7Var;
        this.b = i;
        this.f = chat;
        this.d = user;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        f38 f38Var = this.e;
        switch (b) {
            case 0:
                pq7 pq7Var = (pq7) f38Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                pq7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    pq7Var.getMessagesStorage().i2(chat != null ? -chat.id : this.d.id, arrayList, !this.c, -1, 0, false, null);
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                cn.g3(new me5((gq8) f38Var, (String) obj, this.b, tLObject, this.c, this.d));
                break;
        }
    }

    public /* synthetic */ ko7(gq8 gq8Var, String str, int i, boolean z, TLRPC.User user) {
        this.e = gq8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = user;
    }
}
