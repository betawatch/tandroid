// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nt7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ff7(kh7 kh7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = kh7Var;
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
        nt7 nt7Var = this.d;
        switch (b) {
            case 0:
                kh7 kh7Var = (kh7) nt7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                kh7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    kh7Var.getMessagesStorage().f2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                pl.e3(new j65((lr7) nt7Var, tLObject, (hr7) obj2, this.b, (String) obj, this.c));
                break;
            default:
                pl.e3(new j65((sf8) nt7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                break;
        }
    }

    public /* synthetic */ ff7(lr7 lr7Var, hr7 hr7Var, int i, String str, boolean z) {
        this.d = lr7Var;
        this.e = hr7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ ff7(sf8 sf8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = sf8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
