// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m25 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w25 b;

    public /* synthetic */ m25(w25 w25Var, byte b) {
        this.a = b;
        this.b = w25Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        w25 w25Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                w25Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = w25Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = oj7.s1(w25Var.a).Y1(ilc.h(w25Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(w25Var.a).sendRequest(updatebirthday, new oo0((Object) w25Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                oj7.s1(w25Var.a).j2();
                oj7.s1(w25Var.a).w4(0L, "BIRTHDAY_SETUP");
                uv7.f(w25Var.a).k(uv7.u1, new Object[0]);
                w25Var.e2.O(true);
                break;
        }
    }
}
