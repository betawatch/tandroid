// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class if7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ut7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ if7(qh7 qh7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = qh7Var;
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
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                qh7 qh7Var = (qh7) ut7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                qh7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    qh7Var.getMessagesStorage().f2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                ul.e3(new p65((rr7) ut7Var, tLObject, (nr7) obj2, this.b, (String) obj, this.c));
                break;
            default:
                ul.e3(new p65((zf8) ut7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                break;
        }
    }

    public /* synthetic */ if7(rr7 rr7Var, nr7 nr7Var, int i, String str, boolean z) {
        this.d = rr7Var;
        this.e = nr7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ if7(zf8 zf8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = zf8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
