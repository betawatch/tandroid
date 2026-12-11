// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nu7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bg7(li7 li7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = li7Var;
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
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                li7 li7Var = (li7) nu7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                li7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    li7Var.getMessagesStorage().f2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                am.f3(new u75((ms7) nu7Var, tLObject, (is7) obj2, this.b, (String) obj, this.c));
                break;
            default:
                am.f3(new u75((vg8) nu7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                break;
        }
    }

    public /* synthetic */ bg7(ms7 ms7Var, is7 is7Var, int i, String str, boolean z) {
        this.d = ms7Var;
        this.e = is7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ bg7(vg8 vg8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = vg8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
