// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j05 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t05 b;

    public /* synthetic */ j05(t05 t05Var, byte b) {
        this.a = b;
        this.b = t05Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        t05 t05Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                t05Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = t05Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = kh7.s1(t05Var.a).Y1(nic.h(t05Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(t05Var.a).sendRequest(updatebirthday, new do0((Object) t05Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                kh7.s1(t05Var.a).j2();
                kh7.s1(t05Var.a).w4(0L, "BIRTHDAY_SETUP");
                rt7.f(t05Var.a).k(rt7.u1, new Object[0]);
                t05Var.e2.O(true);
                break;
        }
    }
}
