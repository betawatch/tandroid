// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bh7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ov7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bh7(mj7 mj7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = mj7Var;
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
        ov7 ov7Var = this.d;
        switch (b) {
            case 0:
                mj7 mj7Var = (mj7) ov7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                mj7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    mj7Var.getMessagesStorage().i2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                bm.f3(new n85((nt7) ov7Var, tLObject, (jt7) obj2, this.b, (String) obj, this.c));
                break;
            default:
                bm.f3(new n85((ai8) ov7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                break;
        }
    }

    public /* synthetic */ bh7(nt7 nt7Var, jt7 jt7Var, int i, String str, boolean z) {
        this.d = nt7Var;
        this.e = jt7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ bh7(ai8 ai8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = ai8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
