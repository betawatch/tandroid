// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ hq7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ad7(ef7 ef7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = ef7Var;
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
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                ef7 ef7Var = (ef7) hq7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ef7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    ef7Var.getMessagesStorage().e2(chat != null ? -chat.id : user.id, arrayList, !this.c, -1, 0, false, null);
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                hl.d3(new i45((e) hq7Var, obj2, this.b, obj, this.c, tLObject, (byte) 1));
                break;
            default:
                hl.d3(new i45((e) hq7Var, obj2, this.b, (Object) tLObject, this.c, (TLObject) obj, (byte) 2));
                break;
        }
    }

    public /* synthetic */ ad7(ep7 ep7Var, bp7 bp7Var, int i, String str, boolean z) {
        this.d = ep7Var;
        this.e = bp7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ ad7(qc8 qc8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = qc8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
