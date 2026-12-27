// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ m28 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qn7(wp7 wp7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.e = wp7Var;
        this.b = i;
        this.f = chat;
        this.d = user;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        m28 m28Var = this.e;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) m28Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                wp7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    wp7Var.getMessagesStorage().j2(chat != null ? -chat.id : this.d.id, arrayList, !this.c, -1, 0, false, null);
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                an.h3(new ee5((bp8) m28Var, (String) obj, this.b, tLObject, this.c, this.d));
                break;
        }
    }

    public /* synthetic */ qn7(bp8 bp8Var, String str, int i, boolean z, TLRPC.User user) {
        this.e = bp8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = user;
    }
}
