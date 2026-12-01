// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz4 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz4 b;

    public /* synthetic */ gz4(qz4 qz4Var, byte b) {
        this.a = b;
        this.b = qz4Var;
    }

    @Override // shc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        qz4 qz4Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                qz4Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = qz4Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = fg7.s1(qz4Var.a).Y1(bgc.h(qz4Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(qz4Var.a).sendRequest(updatebirthday, new qn0((Object) qz4Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                fg7.s1(qz4Var.a).j2();
                fg7.s1(qz4Var.a).v4(0L, "BIRTHDAY_SETUP");
                nr7.f(qz4Var.a).k(nr7.s1, new Object[0]);
                qz4Var.e2.O(true);
                break;
        }
    }
}
