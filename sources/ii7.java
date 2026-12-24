// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ tw7 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ii7(pk7 pk7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.e = pk7Var;
        this.b = i;
        this.f = chat;
        this.d = user;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        tw7 tw7Var = this.e;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) tw7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                pk7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    pk7Var.getMessagesStorage().i2(chat != null ? -chat.id : this.d.id, arrayList, !this.c, -1, 0, false, null);
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                bm.g3(new x85((rj8) tw7Var, (String) obj, this.b, tLObject, this.c, this.d));
                break;
        }
    }

    public /* synthetic */ ii7(rj8 rj8Var, String str, int i, boolean z, TLRPC.User user) {
        this.e = rj8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = user;
    }
}
