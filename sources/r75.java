// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r75 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b85 b;

    public /* synthetic */ r75(b85 b85Var, byte b) {
        this.a = b;
        this.b = b85Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        b85 b85Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                b85Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = b85Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                tuc tucVar = new tuc();
                tucVar.birthday = tL_birthday2;
                TLRPC.UserFull c2 = kq7.w1(b85Var.a).c2(mfe.h(b85Var.a).e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(b85Var.a).sendRequest(tucVar, new aq0((Object) b85Var, (Object) c2, (Object) tL_birthday, (byte) 27), 1024);
                kq7.w1(b85Var.a).n2();
                kq7.w1(b85Var.a).C4(0L, "BIRTHDAY_SETUP");
                e38.f(b85Var.a).k(e38.u1, new Object[0]);
                b85Var.h2.O(true);
                break;
        }
    }
}
